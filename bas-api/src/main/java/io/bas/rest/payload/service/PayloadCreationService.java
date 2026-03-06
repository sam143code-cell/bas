package io.bas.rest.payload.service;

import static io.bas.helper.StreamHelper.fromIterable;
import static io.bas.helper.StreamHelper.iterableToSet;
import static io.bas.rest.payload.PayloadUtils.validateArchitecture;

import io.bas.config.cache.LicenseCacheManager;
import io.bas.database.model.*;
import io.bas.database.repository.AttackPatternRepository;
import io.bas.database.repository.PayloadRepository;
import io.bas.database.repository.TagRepository;
import io.bas.ee.Ee;
import io.bas.rest.document.DocumentService;
import io.bas.rest.domain.DomainService;
import io.bas.rest.payload.PayloadUtils;
import io.bas.rest.payload.form.PayloadCreateInput;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class PayloadCreationService {

  private final PayloadUtils payloadUtils;

  private final PayloadService payloadService;
  private final Ee eeService;
  private final LicenseCacheManager licenseCacheManager;

  private final TagRepository tagRepository;
  private final AttackPatternRepository attackPatternRepository;
  private final PayloadRepository payloadRepository;
  private final DocumentService documentService;
  private final DomainService domainService;

  @Transactional(rollbackOn = Exception.class)
  public Payload createPayload(PayloadCreateInput input) {
    if (eeService.isEnterpriseLicenseInactive(licenseCacheManager.getEnterpriseEditionInfo())) {
      input.setDetectionRemediations(null);
    }
    List<AttackPattern> attackPatterns =
        fromIterable(attackPatternRepository.findAllById(input.getAttackPatternsIds()));
    return create(input, attackPatterns);
  }

  private Payload create(PayloadCreateInput input, List<AttackPattern> attackPatterns) {
    PayloadType payloadType = PayloadType.fromString(input.getType());
    validateArchitecture(payloadType.key, input.getExecutionArch());

    Payload payload = payloadType.getPayloadSupplier().get();
    payloadUtils.copyProperties(input, payload);

    payload.setAttackPatterns(attackPatterns);
    payload.setTags(iterableToSet(tagRepository.findAllById(input.getTagIds())));
    payload.setDomains(iterableToSet(domainService.findAllById(input.getDomainIds())));

    if (payload instanceof Executable executable) {
      executable.setExecutableFile(documentService.document(input.getExecutableFile()));
    } else if (payload instanceof FileDrop fileDrop) {
      fileDrop.setFileDropFile(documentService.document(input.getFileDropFile()));
    }

    Payload saved = payloadRepository.save(payload);
    payloadService.updateInjectorContractsForPayload(saved);
    return saved;
  }
}

package io.bas.utils.fixtures;

import static io.bas.integration.impl.injectors.email.EmailInjectorIntegration.EMAIL_INJECTOR_ID;

import io.bas.database.model.Injector;
import io.bas.database.repository.InjectorRepository;
import io.bas.injectors.email.EmailContract;
import io.bas.injectors.bas.BASImplantContract;
import io.bas.integration.Manager;
import io.bas.integration.impl.injectors.bas.BasInjectorIntegrationFactory;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InjectorFixture {
  @Autowired InjectorRepository injectorRepository;
  @Autowired private BasInjectorIntegrationFactory basInjectorIntegrationFactory;

  public static Injector createDefaultPayloadInjector() {
    Injector injector =
        createInjector(
            UUID.randomUUID().toString(),
            UUID.randomUUID().toString(),
            UUID.randomUUID().toString());
    injector.setPayloads(true);
    return injector;
  }

  public static Injector createInjector(String id, String name, String type) {
    Injector injector = new Injector();
    injector.setId(id);
    injector.setName(name);
    injector.setType(type);
    injector.setExternal(false);
    injector.setCreatedAt(Instant.now());
    injector.setUpdatedAt(Instant.now());
    return injector;
  }

  public static Injector createDefaultInjector(String injectorName) {
    return createInjector(
        UUID.randomUUID().toString(), injectorName, injectorName.toLowerCase().replace(" ", "-"));
  }

  private Injector initializeBASImplantInjector() {
    try {
      new Manager(List.of(basInjectorIntegrationFactory)).monitorIntegrations();
    } catch (Exception e) {
      throw new RuntimeException("Failed to initialize BAS Implant Injector", e);
    }

    return injectorRepository
        .findByType(BASImplantContract.TYPE)
        .orElseThrow(
            () ->
                new IllegalStateException(
                    "Injector not found after initialization: " + BASImplantContract.TYPE));
  }

  public Injector createBASEmailInjector() {
    return createInjector(EMAIL_INJECTOR_ID, "Email", EmailContract.TYPE);
  }

  public Injector getWellKnownOaevImplantInjector() {
    Injector injector =
        injectorRepository
            .findByType(BASImplantContract.TYPE)
            .orElseGet(this::initializeBASImplantInjector);
    // ensure the injector is marked for payloads
    // some tests not running in a transaction may flip this
    injector.setPayloads(true);
    injectorRepository.save(injector);
    return injector;
  }

  public Injector getWellKnownEmailInjector(boolean isPayload) {
    Optional<Injector> injectorOptional = injectorRepository.findByType(EmailContract.TYPE);
    Injector injector =
        injectorOptional.orElseGet(() -> injectorRepository.save(createBASEmailInjector()));
    // ensure the injector is marked for payloads
    // some tests not running in a transaction may flip this
    injector.setPayloads(isPayload);
    injectorRepository.save(injector);
    return injector;
  }
}

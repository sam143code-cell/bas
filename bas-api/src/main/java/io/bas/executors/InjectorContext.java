package io.bas.executors;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.bas.config.BASConfig;
import io.bas.database.repository.DocumentRepository;
import io.bas.service.FileService;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Getter
public class InjectorContext {
  private final BASConfig openAEVConfig;
  private final ObjectMapper mapper;
  private final FileService fileService;
  private final DocumentRepository documentRepository;

  public InjectorContext(
      BASConfig openAEVConfig,
      ObjectMapper mapper,
      FileService fileService,
      DocumentRepository documentRepository) {
    this.openAEVConfig = openAEVConfig;
    this.mapper = mapper;
    this.fileService = fileService;
    this.documentRepository = documentRepository;
  }
}

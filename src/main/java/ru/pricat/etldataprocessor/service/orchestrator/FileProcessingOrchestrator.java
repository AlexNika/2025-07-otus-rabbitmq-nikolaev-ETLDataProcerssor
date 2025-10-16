package ru.pricat.etldataprocessor.service.orchestrator;

import org.springframework.transaction.annotation.Transactional;
import ru.pricat.etldataprocessor.model.dto.history.FileProcessingResult;

public interface FileProcessingOrchestrator {
    @Transactional
    FileProcessingResult processFile(String company, String fileKey);
}

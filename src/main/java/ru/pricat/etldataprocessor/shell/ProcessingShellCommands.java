package ru.pricat.etldataprocessor.shell;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import ru.pricat.etldataprocessor.model.dto.events.PriceItemDto;
import ru.pricat.etldataprocessor.model.dto.history.FileProcessingResult;
import ru.pricat.etldataprocessor.service.messenger.RabbitMQBatchService;
import ru.pricat.etldataprocessor.service.orchestrator.FileProcessingOrchestrator;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Slf4j
@ShellComponent
@RequiredArgsConstructor
public class ProcessingShellCommands {

    private final FileProcessingOrchestrator fileProcessingOrchestrator;

    private final RabbitMQBatchService rabbitMQBatchService;

    @ShellMethod(key = "process-file", value = "Process a file manually (bypass S3 events)")
    public String processFile(String company, String fileKey) {
        log.info("Manual file processing started - Company: {}, File: {}", company, fileKey);
        try {
            FileProcessingResult result = fileProcessingOrchestrator.processFile(company, fileKey);

            return String.format("""
                            Manual Processing Result:
                            Success: %s
                            File: %s
                            Company: %s
                            Items Processed: %d
                            Items Failed: %d
                            Message: %s
                            """,
                    result.isSuccess(),
                    fileKey,
                    company,
                    result.getItemsProcessed(),
                    result.getItemsFailed(),
                    result.getErrorMessage() != null ? result.getErrorMessage() : "No errors"
            );

        } catch (Exception e) {
            log.error("Manual processing failed", e);
            return "Processing failed: " + e.getMessage();
        }
    }

    @ShellMethod(key = "test-retry", value = "Тестирование Retry механизма")
    public String testRetry() {
        PriceItemDto testItem = PriceItemDto.builder()
                .productId("RETRY-TEST")
                .itemId(UUID.randomUUID())
                .productName("Test Product for Retry")
                .price(BigDecimal.valueOf(100))
                .build();

        try {
            rabbitMQBatchService.sendSingleItem(testItem, "test-company", Instant.now(), UUID.randomUUID(), 1);
            return "Сообщение отправлено успешно";
        } catch (Exception e) {
            return "Все попытки отправки исчерпаны: " + e.getMessage();
        }
    }
}

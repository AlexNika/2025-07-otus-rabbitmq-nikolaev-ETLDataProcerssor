package ru.pricat.etldataprocessor.service.messenger;

import ru.pricat.etldataprocessor.model.dto.events.PriceItemDto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface RabbitMQBatchService {
    void sendSingleItem(PriceItemDto item, String company, Instant fileProcessedAt, UUID batchId,
                        Integer totalItemsInBatch);

    void sendBatch(List<PriceItemDto> items, String company, Instant fileProcessedAt, UUID batchId);
}

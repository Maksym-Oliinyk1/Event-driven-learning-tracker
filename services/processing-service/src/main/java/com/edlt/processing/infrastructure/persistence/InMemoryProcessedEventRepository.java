package com.edlt.processing.infrastructure.persistence;

import com.edlt.processing.domain.port.ProcessedEventRepository;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryProcessedEventRepository implements ProcessedEventRepository {

    private final Set<String> processedIds = ConcurrentHashMap.newKeySet();

    @Override
    public boolean hasBeenProcessed(String eventId) {
        return processedIds.contains(eventId);
    }

    @Override
    public void markProcessed(String eventId) {
        processedIds.add(eventId);
    }
}


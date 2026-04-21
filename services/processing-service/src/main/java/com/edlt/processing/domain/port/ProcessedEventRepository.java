package com.edlt.processing.domain.port;

public interface ProcessedEventRepository {

    boolean hasBeenProcessed(String eventId);

    void markProcessed(String eventId);
}


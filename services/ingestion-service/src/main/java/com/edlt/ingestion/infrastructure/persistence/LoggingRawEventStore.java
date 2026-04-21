package com.edlt.ingestion.infrastructure.persistence;

import com.edlt.ingestion.domain.port.RawEventStore;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingRawEventStore implements RawEventStore {

    private static final Logger log = LoggerFactory.getLogger(LoggingRawEventStore.class);

    @Override
    public void save(LearningEventRequest request) {
        log.info("Persisting raw event placeholder for eventId={}", request.eventId());
    }
}


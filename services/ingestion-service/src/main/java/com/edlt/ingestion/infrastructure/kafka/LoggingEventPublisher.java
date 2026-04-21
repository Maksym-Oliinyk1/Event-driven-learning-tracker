package com.edlt.ingestion.infrastructure.kafka;

import com.edlt.ingestion.domain.port.EventPublisher;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingEventPublisher implements EventPublisher {

    private static final Logger log = LoggerFactory.getLogger(LoggingEventPublisher.class);

    @Override
    public void publish(LearningEventRequest request) {
        log.info("Publishing raw learning event {}", request.eventId());
    }
}


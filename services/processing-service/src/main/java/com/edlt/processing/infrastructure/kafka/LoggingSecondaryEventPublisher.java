package com.edlt.processing.infrastructure.kafka;

import com.edlt.processing.domain.port.SecondaryEventPublisher;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingSecondaryEventPublisher implements SecondaryEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(LoggingSecondaryEventPublisher.class);

    @Override
    public void publishFrom(LearningEventRequest event) {
        log.info("Publishing processed/notification placeholder for eventId={}", event.eventId());
    }
}


package com.edlt.processing.infrastructure.persistence;

import com.edlt.processing.domain.port.UserStatisticsUpdater;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingUserStatisticsUpdater implements UserStatisticsUpdater {

    private static final Logger log = LoggerFactory.getLogger(LoggingUserStatisticsUpdater.class);

    @Override
    public void apply(LearningEventRequest event) {
        log.info("Applying aggregation placeholder for eventId={}", event.eventId());
    }
}


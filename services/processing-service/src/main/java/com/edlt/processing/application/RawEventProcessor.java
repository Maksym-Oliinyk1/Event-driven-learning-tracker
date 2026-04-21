package com.edlt.processing.application;

import com.edlt.processing.domain.port.ProcessedEventRepository;
import com.edlt.processing.domain.port.SecondaryEventPublisher;
import com.edlt.processing.domain.port.UserStatisticsUpdater;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.springframework.stereotype.Service;

@Service
public class RawEventProcessor {

    private final ProcessedEventRepository processedEventRepository;
    private final UserStatisticsUpdater userStatisticsUpdater;
    private final SecondaryEventPublisher secondaryEventPublisher;

    public RawEventProcessor(
            ProcessedEventRepository processedEventRepository,
            UserStatisticsUpdater userStatisticsUpdater,
            SecondaryEventPublisher secondaryEventPublisher
    ) {
        this.processedEventRepository = processedEventRepository;
        this.userStatisticsUpdater = userStatisticsUpdater;
        this.secondaryEventPublisher = secondaryEventPublisher;
    }

    public void process(LearningEventRequest event) {
        if (processedEventRepository.hasBeenProcessed(event.eventId())) {
            return;
        }

        userStatisticsUpdater.apply(event);
        processedEventRepository.markProcessed(event.eventId());
        secondaryEventPublisher.publishFrom(event);
    }
}


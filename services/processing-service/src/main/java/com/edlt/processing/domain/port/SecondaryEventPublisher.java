package com.edlt.processing.domain.port;

import com.edlt.shared.contracts.event.LearningEventRequest;

public interface SecondaryEventPublisher {

    void publishFrom(LearningEventRequest event);
}


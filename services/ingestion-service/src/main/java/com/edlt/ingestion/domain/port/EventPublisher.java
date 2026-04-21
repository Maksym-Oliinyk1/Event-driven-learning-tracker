package com.edlt.ingestion.domain.port;

import com.edlt.shared.contracts.event.LearningEventRequest;

public interface EventPublisher {

    void publish(LearningEventRequest request);
}


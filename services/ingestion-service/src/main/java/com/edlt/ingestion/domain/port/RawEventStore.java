package com.edlt.ingestion.domain.port;

import com.edlt.shared.contracts.event.LearningEventRequest;

public interface RawEventStore {

    void save(LearningEventRequest request);
}


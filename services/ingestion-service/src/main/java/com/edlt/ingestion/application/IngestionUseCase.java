package com.edlt.ingestion.application;

import com.edlt.shared.contracts.event.AcceptedEventResponse;
import com.edlt.shared.contracts.event.LearningEventRequest;

public interface IngestionUseCase {

    AcceptedEventResponse submit(LearningEventRequest request);
}


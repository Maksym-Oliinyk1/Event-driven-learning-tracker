package com.edlt.processing.domain.port;

import com.edlt.shared.contracts.event.LearningEventRequest;

public interface UserStatisticsUpdater {

    void apply(LearningEventRequest event);
}


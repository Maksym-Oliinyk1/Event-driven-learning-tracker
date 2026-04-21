package com.edlt.processing.infrastructure.kafka;

import com.edlt.processing.application.RawEventProcessor;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class RawLearningEventListener {

    private final RawEventProcessor rawEventProcessor;

    public RawLearningEventListener(RawEventProcessor rawEventProcessor) {
        this.rawEventProcessor = rawEventProcessor;
    }

    @KafkaListener(topics = "${app.kafka.raw-topic:learning.events.raw}", groupId = "${spring.application.name}")
    public void onMessage(LearningEventRequest event) {
        rawEventProcessor.process(event);
    }
}


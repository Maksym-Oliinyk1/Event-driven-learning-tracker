package com.edlt.ingestion.application;

import com.edlt.ingestion.domain.port.EventPublisher;
import com.edlt.ingestion.domain.port.RawEventStore;
import com.edlt.shared.contracts.event.AcceptedEventResponse;
import com.edlt.shared.contracts.event.LearningEventRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EventIngestionFacade implements IngestionUseCase {

    private final RawEventStore rawEventStore;
    private final EventPublisher eventPublisher;

    public EventIngestionFacade(RawEventStore rawEventStore, EventPublisher eventPublisher) {
        this.rawEventStore = rawEventStore;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public AcceptedEventResponse submit(LearningEventRequest request) {
        LearningEventRequest normalizedRequest = normalize(request);
        rawEventStore.save(normalizedRequest);
        eventPublisher.publish(normalizedRequest);
        return new AcceptedEventResponse(normalizedRequest.eventId(), "ACCEPTED");
    }

    private LearningEventRequest normalize(LearningEventRequest request) {
        String eventId = request.eventId() == null || request.eventId().isBlank()
                ? UUID.randomUUID().toString()
                : request.eventId();

        return new LearningEventRequest(
                eventId,
                request.userId(),
                request.eventType(),
                request.occurredAt(),
                request.source(),
                request.traceId(),
                request.version(),
                request.payload()
        );
    }
}


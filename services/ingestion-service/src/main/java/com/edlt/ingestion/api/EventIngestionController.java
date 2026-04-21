package com.edlt.ingestion.api;

import com.edlt.ingestion.application.IngestionUseCase;
import com.edlt.shared.contracts.event.AcceptedEventResponse;
import com.edlt.shared.contracts.event.LearningEventRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/events")
public class EventIngestionController {

    private final IngestionUseCase ingestionUseCase;

    public EventIngestionController(IngestionUseCase ingestionUseCase) {
        this.ingestionUseCase = ingestionUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public AcceptedEventResponse ingest(@Valid @RequestBody LearningEventRequest request) {
        return ingestionUseCase.submit(request);
    }
}


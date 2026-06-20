package com.homework.reactive_pipeline.controller;

import com.homework.reactive_pipeline.model.SensorEvent;
import com.homework.reactive_pipeline.service.EventPublisherService;
import com.homework.reactive_pipeline.subscriber.SlowSubscriber;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventPublisherService publisherService;

    public EventController(EventPublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<SensorEvent> streamEvents() {
        return publisherService.getSensorStream();
    }

    @GetMapping("/trigger-demo")
    public String triggerConsoleDemo() {
        publisherService.getSensorStream().subscribe(new SlowSubscriber());
        return "Demo started! Please check your IDE console.";
    }
}
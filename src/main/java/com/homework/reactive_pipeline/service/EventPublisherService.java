package com.homework.reactive_pipeline.service;

import com.homework.reactive_pipeline.model.SensorEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.UUID;

@Service
public class EventPublisherService {

    public Flux<SensorEvent> getSensorStream() {
        // Generates a new event every 10 milliseconds
        return Flux.interval(Duration.ofMillis(10))
                .map(tick -> new SensorEvent(
                        UUID.randomUUID().toString(),
                        Math.random() * 100,
                        System.currentTimeMillis()
                ))
                .onBackpressureDrop();
    }
}

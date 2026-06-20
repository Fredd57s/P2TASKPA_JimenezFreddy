package com.homework.reactive_pipeline.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SensorEvent {
    private String eventId;
    private double temperature;
    private long timestamp;
}

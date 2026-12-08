package com.ywjeon.platform_api.reading;

import java.time.Instant;

public record Reading(String sensorId, double temperature, Instant measuredAt) {
    public Reading {
        if (temperature < -40 || temperature > 80) {
            throw new IllegalArgumentException("Temperature must be between -40 and 80 but was " + temperature);
        }
    }
}
package com.ywjeon.platform_api.reading;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class ReadingTest {

    @Test
    public void testReading() {
        Instant at = Instant.parse("2026-12-09T00:00:00Z");
        Reading reading = new Reading("test1", 25.0, at);
        assertEquals("test1", reading.sensorId());
        assertEquals(25.0, reading.temperature());
        assertEquals(at, reading.measuredAt());
        assertThrows(IllegalArgumentException.class, () -> new Reading("test1", 100.0, at));
    }
}

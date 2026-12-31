package com.vsbec.itvault.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CodingTelemetryServiceTest {

    private final CodingTelemetryService service = new CodingTelemetryService();

    @Test
    void extractsLeetCodeUsernameAndCalculatesDelta() {
        assertEquals("tharun4743", service.extractLeetCodeUsername("https://leetcode.com/u/tharun4743/"));
        assertEquals(5, service.calculateDelta(10, 15));
        assertEquals(0, service.calculateDelta(20, 15));
    }
}

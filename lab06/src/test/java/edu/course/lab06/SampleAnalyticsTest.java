package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SampleAnalyticsTest {
    private final SampleAnalytics analytics = new SampleAnalytics();
    private final DataSample first = new DataSample("a", "sensor", 15, SampleStatus.NEW);
    private final DataSample second = new DataSample("c", "upload", 3, SampleStatus.READY);
    private final DataSample third = new DataSample("b", "sensor", 3, SampleStatus.NEW);

    @Test
    void countsObservationsByStatus() {
        assertEquals(Map.of(SampleStatus.NEW, 2, SampleStatus.READY, 1),
                analytics.countByStatus(List.of(first, second, third)));
    }

    @Test
    void collectsUniqueSources() {
        assertEquals(Set.of("sensor", "upload"),
                analytics.uniqueSources(List.of(first, second, third)));
    }

    @Test
    void sortsCopyByFeatureCountThenId() {
        List<DataSample> input = new ArrayList<>(List.of(first, second, third));

        List<DataSample> sorted = analytics.sortedByFeatureCountAndId(input);

        assertEquals(List.of(third, second, first), sorted);
        assertEquals(List.of(first, second, third), input);
        assertNotSame(input, sorted);
    }

    @Test
    void handlesEmptyInput() {
        List<DataSample> input = List.of();

        assertTrue(analytics.countByStatus(input).isEmpty());
        assertTrue(analytics.uniqueSources(input).isEmpty());
        assertTrue(analytics.sortedByFeatureCountAndId(input).isEmpty());
    }
}

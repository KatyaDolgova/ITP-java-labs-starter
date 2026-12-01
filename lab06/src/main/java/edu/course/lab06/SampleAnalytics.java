package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SampleAnalytics {
    public Map<SampleStatus, Integer> countByStatus(List<DataSample> samples) {
        Map<SampleStatus, Integer> counts = new EnumMap<>(SampleStatus.class);
        for (DataSample sample : samples) {
            SampleStatus status = sample.getStatus();
            counts.put(status, counts.getOrDefault(status, 0) + 1);
        }
        return counts;
    }

    public Set<String> uniqueSources(List<DataSample> samples) {
        Set<String> sources = new HashSet<>();
        for (DataSample sample : samples) {
            sources.add(sample.getSource());
        }
        return sources;
    }

    public List<DataSample> sortedByFeatureCountAndId(List<DataSample> samples) {
        List<DataSample> sorted = new ArrayList<>(samples);
        sorted.sort(Comparator.comparingInt(DataSample::getFeatureCount)
                .thenComparing(DataSample::getId));
        return sorted;
    }
}

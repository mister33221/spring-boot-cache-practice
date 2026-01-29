package com.example.cachelab.support;

import com.example.cachelab.model.LoadProfile;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class MetricsCollector {
    public Map<String, Double> collect(String seedKey, LoadProfile profile) {
        long seed = seedKey.hashCode();
        Random random = new Random(seed);
        double hitRate = 0.6 + random.nextDouble() * 0.3;
        double missRate = 1.0 - hitRate;
        double avgLatencyMs = 20 + random.nextDouble() * 80;
        double errorCount = random.nextInt(5);

        Map<String, Double> metrics = new HashMap<>();
        metrics.put("hit_rate", round(hitRate));
        metrics.put("miss_rate", round(missRate));
        metrics.put("avg_latency_ms", round(avgLatencyMs));
        metrics.put("error_count", errorCount);
        metrics.put("rps", (double) profile.getRps());
        return metrics;
    }

    private double round(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}

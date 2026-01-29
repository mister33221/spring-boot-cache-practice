package com.example.cachelab.service;

import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.MetricsCollector;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class WriteBehindService {
    private final MetricsCollector metricsCollector = new MetricsCollector();

    public Map<String, Double> simulate(LoadProfile profile) {
        String seedKey = "WRITE_BEHIND" + profile.getRps() + profile.getDurationSeconds();
        Map<String, Double> metrics = metricsCollector.collect(seedKey, profile);
        double avgLatency = metrics.getOrDefault("avg_latency_ms", 0.0) + 20;
        metrics.put("avg_latency_ms", avgLatency);
        return metrics;
    }
}

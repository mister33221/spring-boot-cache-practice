package com.example.cachelab.service;

import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.MetricsCollector;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class HotspotBreakdownScenarioService {
    private final MetricsCollector metricsCollector = new MetricsCollector();

    public Map<String, Double> simulate(LoadProfile profile) {
        String seedKey = "HOTSPOT_BREAKDOWN" + profile.getRps() + profile.getHotspotRatio();
        Map<String, Double> metrics = metricsCollector.collect(seedKey, profile);
        double avgLatency = metrics.getOrDefault("avg_latency_ms", 0.0) + 50;
        metrics.put("avg_latency_ms", avgLatency);
        return metrics;
    }
}

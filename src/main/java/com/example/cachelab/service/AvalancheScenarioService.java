package com.example.cachelab.service;

import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.MetricsCollector;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AvalancheScenarioService {
    private final MetricsCollector metricsCollector = new MetricsCollector();

    public Map<String, Double> simulate(LoadProfile profile) {
        String seedKey = "AVALANCHE" + profile.getRps() + profile.getDurationSeconds();
        Map<String, Double> metrics = metricsCollector.collect(seedKey, profile);
        double errorCount = metrics.getOrDefault("error_count", 0.0) + 5;
        metrics.put("error_count", errorCount);
        return metrics;
    }
}

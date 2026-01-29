package com.example.cachelab.service;

import com.example.cachelab.model.Enums;
import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.MetricsCollector;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PenetrationScenarioService {
    private final MetricsCollector metricsCollector = new MetricsCollector();

    public Map<String, Double> simulate(LoadProfile profile, List<Enums.StrategyType> strategies) {
        String seedKey = "PENETRATION" + strategies + profile.getRps() + profile.getDurationSeconds();
        Map<String, Double> metrics = metricsCollector.collect(seedKey, profile);
        double hitRate = metrics.getOrDefault("hit_rate", 0.0);

        if (strategies.contains(Enums.StrategyType.NULL_VALUE)) {
            hitRate += 0.1;
        }
        if (strategies.contains(Enums.StrategyType.MUTEX)) {
            hitRate += 0.05;
        }
        if (strategies.contains(Enums.StrategyType.RATE_LIMIT)) {
            hitRate += 0.03;
        }
        hitRate = Math.min(0.95, hitRate);
        metrics.put("hit_rate", hitRate);
        metrics.put("miss_rate", Math.max(0.0, 1.0 - hitRate));
        return metrics;
    }
}

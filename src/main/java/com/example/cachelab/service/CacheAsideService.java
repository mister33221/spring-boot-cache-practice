package com.example.cachelab.service;

import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.MetricsCollector;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CacheAsideService {
    private final MetricsCollector metricsCollector = new MetricsCollector();

    public Map<String, Double> simulate(LoadProfile profile) {
        String seedKey = "CACHE_ASIDE" + profile.getRps() + profile.getDurationSeconds();
        return metricsCollector.collect(seedKey, profile);
    }
}

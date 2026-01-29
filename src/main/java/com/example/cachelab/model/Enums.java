package com.example.cachelab.model;

public final class Enums {
    private Enums() {}

    public enum ScenarioCode {
        PENETRATION,
        HOTSPOT_BREAKDOWN,
        AVALANCHE,
        STRATEGY_COMPARE
    }

    public enum StrategyType {
        CACHE_ASIDE,
        WRITE_BEHIND,
        NULL_VALUE,
        MUTEX,
        RATE_LIMIT
    }
}

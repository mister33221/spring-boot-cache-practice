package com.example.cachelab.service.penetration;

public class RateLimitStrategy {
    public double adjustHitRate(double hitRate) {
        return Math.min(0.95, hitRate + 0.03);
    }
}

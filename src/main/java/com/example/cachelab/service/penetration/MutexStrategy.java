package com.example.cachelab.service.penetration;

public class MutexStrategy {
    public double adjustHitRate(double hitRate) {
        return Math.min(0.95, hitRate + 0.05);
    }
}

package com.example.cachelab.support;

import com.example.cachelab.model.LoadProfile;

public class LoadGenerator {
    public int estimateTotalRequests(LoadProfile profile) {
        return profile.getRps() * profile.getDurationSeconds();
    }
}

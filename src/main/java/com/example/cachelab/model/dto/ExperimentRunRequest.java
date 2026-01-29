package com.example.cachelab.model.dto;

import java.util.ArrayList;
import java.util.List;

public class ExperimentRunRequest {
    private List<String> strategyTypes = new ArrayList<>();
    private Long loadProfileId;

    public List<String> getStrategyTypes() {
        return strategyTypes;
    }

    public void setStrategyTypes(List<String> strategyTypes) {
        this.strategyTypes = strategyTypes;
    }

    public Long getLoadProfileId() {
        return loadProfileId;
    }

    public void setLoadProfileId(Long loadProfileId) {
        this.loadProfileId = loadProfileId;
    }
}

package com.example.cachelab.model.dto;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public class ObservationResultResponse {
    private Long id;
    private Long scenarioId;
    private List<Long> strategyIds;
    private Instant startedAt;
    private Instant finishedAt;
    private Map<String, Double> metrics;
    private String summary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Long scenarioId) {
        this.scenarioId = scenarioId;
    }

    public List<Long> getStrategyIds() {
        return strategyIds;
    }

    public void setStrategyIds(List<Long> strategyIds) {
        this.strategyIds = strategyIds;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(Instant finishedAt) {
        this.finishedAt = finishedAt;
    }

    public Map<String, Double> getMetrics() {
        return metrics;
    }

    public void setMetrics(Map<String, Double> metrics) {
        this.metrics = metrics;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}

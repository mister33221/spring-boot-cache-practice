package com.example.cachelab.controller;

import com.example.cachelab.model.Enums;
import com.example.cachelab.model.ExperimentScenario;
import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.model.ObservationResult;
import com.example.cachelab.model.dto.ObservationResultResponse;
import com.example.cachelab.model.dto.StrategyCompareRequest;
import com.example.cachelab.service.CacheAsideService;
import com.example.cachelab.service.WriteBehindService;
import com.example.cachelab.support.SummaryFormatter;
import com.example.cachelab.support.repo.ExperimentScenarioRepository;
import com.example.cachelab.support.repo.LoadProfileRepository;
import com.example.cachelab.support.repo.ObservationResultRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Tag(name = "Strategy Compare", description = "Cache Aside 與 Write Behind 比較")
@RestController
@RequestMapping("/api/experiments")
public class StrategyCompareController {
    private final CacheAsideService cacheAsideService;
    private final WriteBehindService writeBehindService;
    private final LoadProfileRepository loadProfileRepository;
    private final ExperimentScenarioRepository scenarioRepository;
    private final ObservationResultRepository observationResultRepository;
    private final SummaryFormatter summaryFormatter;

    public StrategyCompareController(CacheAsideService cacheAsideService,
                                     WriteBehindService writeBehindService,
                                     LoadProfileRepository loadProfileRepository,
                                     ExperimentScenarioRepository scenarioRepository,
                                     ObservationResultRepository observationResultRepository,
                                     SummaryFormatter summaryFormatter) {
        this.cacheAsideService = cacheAsideService;
        this.writeBehindService = writeBehindService;
        this.loadProfileRepository = loadProfileRepository;
        this.scenarioRepository = scenarioRepository;
        this.observationResultRepository = observationResultRepository;
        this.summaryFormatter = summaryFormatter;
    }

    @Operation(summary = "比較 Cache Aside 與 Write Behind")
    @PostMapping("/compare")
    public ObservationResultResponse compare(@RequestBody StrategyCompareRequest request) {
        ExperimentScenario scenario = scenarioRepository.findByCode(Enums.ScenarioCode.STRATEGY_COMPARE)
                .orElseThrow(() -> new IllegalArgumentException("情境不存在"));
        LoadProfile profile = loadProfileRepository.findById(request.getLoadProfileId())
                .orElseThrow(() -> new IllegalArgumentException("負載設定不存在"));

        Map<String, Double> cacheAsideMetrics = cacheAsideService.simulate(profile);
        Map<String, Double> writeBehindMetrics = writeBehindService.simulate(profile);

        Map<String, Double> merged = new HashMap<>();
        merged.putAll(cacheAsideMetrics);
        merged.put("write_behind_avg_latency_ms", writeBehindMetrics.get("avg_latency_ms"));

        ObservationResult result = new ObservationResult();
        result.setScenarioId(scenario.getId());
        result.setStartedAt(Instant.now());
        result.setFinishedAt(Instant.now());
        result.setMetrics(merged);

        String summary = summaryFormatter.format(scenario.getName(), "Cache Aside, Write Behind", profile, merged);
        result.setSummary(summary);
        ObservationResult saved = observationResultRepository.save(result);

        ObservationResultResponse response = new ObservationResultResponse();
        response.setId(saved.getId());
        response.setScenarioId(saved.getScenarioId());
        response.setStartedAt(saved.getStartedAt());
        response.setFinishedAt(saved.getFinishedAt());
        response.setMetrics(saved.getMetrics());
        response.setSummary(saved.getSummary());
        return response;
    }
}

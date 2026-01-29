package com.example.cachelab.service;

import com.example.cachelab.model.CacheStrategy;
import com.example.cachelab.model.Enums;
import com.example.cachelab.model.ExperimentScenario;
import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.model.ObservationResult;
import com.example.cachelab.model.dto.ExperimentRunRequest;
import com.example.cachelab.model.dto.ObservationResultResponse;
import com.example.cachelab.support.SummaryFormatter;
import com.example.cachelab.support.repo.CacheStrategyRepository;
import com.example.cachelab.support.repo.ExperimentScenarioRepository;
import com.example.cachelab.support.repo.LoadProfileRepository;
import com.example.cachelab.support.repo.ObservationResultRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExperimentRunnerService {
    private final ExperimentScenarioRepository scenarioRepository;
    private final CacheStrategyRepository strategyRepository;
    private final LoadProfileRepository loadProfileRepository;
    private final ObservationResultRepository observationResultRepository;
    private final PenetrationScenarioService penetrationScenarioService;
    private final HotspotBreakdownScenarioService breakdownScenarioService;
    private final AvalancheScenarioService avalancheScenarioService;
    private final SummaryFormatter summaryFormatter;

    public ExperimentRunnerService(ExperimentScenarioRepository scenarioRepository,
                                   CacheStrategyRepository strategyRepository,
                                   LoadProfileRepository loadProfileRepository,
                                   ObservationResultRepository observationResultRepository,
                                   PenetrationScenarioService penetrationScenarioService,
                                   HotspotBreakdownScenarioService breakdownScenarioService,
                                   AvalancheScenarioService avalancheScenarioService,
                                   SummaryFormatter summaryFormatter) {
        this.scenarioRepository = scenarioRepository;
        this.strategyRepository = strategyRepository;
        this.loadProfileRepository = loadProfileRepository;
        this.observationResultRepository = observationResultRepository;
        this.penetrationScenarioService = penetrationScenarioService;
        this.breakdownScenarioService = breakdownScenarioService;
        this.avalancheScenarioService = avalancheScenarioService;
        this.summaryFormatter = summaryFormatter;
    }

    public ObservationResultResponse runScenario(Enums.ScenarioCode code, ExperimentRunRequest request) {
        ExperimentScenario scenario = scenarioRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("情境不存在"));
        LoadProfile profile = resolveProfile(request.getLoadProfileId(), scenario.getDefaultLoadProfileId());

        List<Enums.StrategyType> strategyTypes = request.getStrategyTypes().stream()
                .map(Enums.StrategyType::valueOf)
                .toList();

        List<CacheStrategy> strategies = new ArrayList<>();
        for (Enums.StrategyType type : strategyTypes) {
            strategies.add(strategyRepository.findByType(type)
                    .orElseThrow(() -> new IllegalArgumentException("策略不存在: " + type)));
        }

        Map<String, Double> metrics;
        if (code == Enums.ScenarioCode.PENETRATION) {
            metrics = penetrationScenarioService.simulate(profile, strategyTypes);
        } else if (code == Enums.ScenarioCode.HOTSPOT_BREAKDOWN) {
            metrics = breakdownScenarioService.simulate(profile);
        } else if (code == Enums.ScenarioCode.AVALANCHE) {
            metrics = avalancheScenarioService.simulate(profile);
        } else {
            throw new IllegalArgumentException("不支援的情境" + code);
        }

        ObservationResult result = new ObservationResult();
        result.setScenarioId(scenario.getId());
        result.setStrategyIds(strategies.stream().map(CacheStrategy::getId).toList());
        result.setStartedAt(Instant.now());
        result.setFinishedAt(Instant.now());
        result.setMetrics(metrics);

        String strategyNames = strategies.stream().map(CacheStrategy::getName).collect(Collectors.joining(", "));
        String summary = summaryFormatter.format(scenario.getName(), strategyNames, profile, metrics);
        result.setSummary(summary);

        ObservationResult saved = observationResultRepository.save(result);
        return toResponse(saved);
    }

    private LoadProfile resolveProfile(Long requestId, Long defaultId) {
        Long id = requestId != null ? requestId : defaultId;
        return loadProfileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("負載設定不存在"));
    }

    private ObservationResultResponse toResponse(ObservationResult result) {
        ObservationResultResponse response = new ObservationResultResponse();
        response.setId(result.getId());
        response.setScenarioId(result.getScenarioId());
        response.setStrategyIds(result.getStrategyIds());
        response.setStartedAt(result.getStartedAt());
        response.setFinishedAt(result.getFinishedAt());
        response.setMetrics(result.getMetrics());
        response.setSummary(result.getSummary());
        return response;
    }
}

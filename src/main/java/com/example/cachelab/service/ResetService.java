package com.example.cachelab.service;

import com.example.cachelab.support.DataSeeder;
import com.example.cachelab.support.repo.CacheStrategyRepository;
import com.example.cachelab.support.repo.DataItemRepository;
import com.example.cachelab.support.repo.ExperimentScenarioRepository;
import com.example.cachelab.support.repo.LoadProfileRepository;
import com.example.cachelab.support.repo.ObservationResultRepository;
import org.springframework.stereotype.Service;

@Service
public class ResetService {
    private final CacheStrategyRepository strategyRepository;
    private final ExperimentScenarioRepository scenarioRepository;
    private final LoadProfileRepository loadProfileRepository;
    private final ObservationResultRepository observationResultRepository;
    private final DataItemRepository dataItemRepository;
    private final DataSeeder dataSeeder;

    public ResetService(CacheStrategyRepository strategyRepository,
                        ExperimentScenarioRepository scenarioRepository,
                        LoadProfileRepository loadProfileRepository,
                        ObservationResultRepository observationResultRepository,
                        DataItemRepository dataItemRepository,
                        DataSeeder dataSeeder) {
        this.strategyRepository = strategyRepository;
        this.scenarioRepository = scenarioRepository;
        this.loadProfileRepository = loadProfileRepository;
        this.observationResultRepository = observationResultRepository;
        this.dataItemRepository = dataItemRepository;
        this.dataSeeder = dataSeeder;
    }

    public void resetAll() {
        observationResultRepository.deleteAll();
        dataItemRepository.deleteAll();
        scenarioRepository.deleteAll();
        strategyRepository.deleteAll();
        loadProfileRepository.deleteAll();
        dataSeeder.seed();
    }
}

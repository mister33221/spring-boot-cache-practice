package com.example.cachelab.support;

import com.example.cachelab.model.CacheStrategy;
import com.example.cachelab.model.Enums;
import com.example.cachelab.model.ExperimentScenario;
import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.repo.CacheStrategyRepository;
import com.example.cachelab.support.repo.ExperimentScenarioRepository;
import com.example.cachelab.support.repo.LoadProfileRepository;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DataSeeder {
    private final CacheStrategyRepository strategyRepository;
    private final ExperimentScenarioRepository scenarioRepository;
    private final LoadProfileRepository loadProfileRepository;

    public DataSeeder(CacheStrategyRepository strategyRepository,
                      ExperimentScenarioRepository scenarioRepository,
                      LoadProfileRepository loadProfileRepository) {
        this.strategyRepository = strategyRepository;
        this.scenarioRepository = scenarioRepository;
        this.loadProfileRepository = loadProfileRepository;
    }

    @PostConstruct
    public void seed() {
        if (loadProfileRepository.count() == 0) {
            LoadProfile profile = new LoadProfile();
            profile.setRps(200);
            profile.setDurationSeconds(30);
            profile.setConcurrency(50);
            profile.setHotspotRatio(0.8);
            loadProfileRepository.save(profile);
        }

        seedStrategy(Enums.StrategyType.NULL_VALUE, "空值快取", "查不到資料時仍快取空值");
        seedStrategy(Enums.StrategyType.MUTEX, "互斥鎖", "同一 key 僅允許單一查詢落庫");
        seedStrategy(Enums.StrategyType.RATE_LIMIT, "限流", "限制同時間落庫請求量");
        seedStrategy(Enums.StrategyType.CACHE_ASIDE, "Cache Aside", "讀旁路策略");
        seedStrategy(Enums.StrategyType.WRITE_BEHIND, "Write Behind", "延遲寫入策略");

        LoadProfile defaultProfile = loadProfileRepository.findAll().get(0);
        seedScenario(Enums.ScenarioCode.PENETRATION, "快取穿透", "大量查詢不存在資料", defaultProfile.getId());
        seedScenario(Enums.ScenarioCode.HOTSPOT_BREAKDOWN, "快取擊穿", "熱點資料失效造成壓力", defaultProfile.getId());
        seedScenario(Enums.ScenarioCode.AVALANCHE, "快取雪崩", "大量快取同時失效", defaultProfile.getId());
        seedScenario(Enums.ScenarioCode.STRATEGY_COMPARE, "策略比較", "Cache Aside vs Write Behind", defaultProfile.getId());
    }

    private void seedStrategy(Enums.StrategyType type, String name, String description) {
        strategyRepository.findByType(type).orElseGet(() -> {
            CacheStrategy strategy = new CacheStrategy();
            strategy.setType(type);
            strategy.setName(name);
            strategy.setDescription(description);
            return strategyRepository.save(strategy);
        });
    }

    private void seedScenario(Enums.ScenarioCode code, String name, String description, Long defaultProfileId) {
        scenarioRepository.findByCode(code).orElseGet(() -> {
            ExperimentScenario scenario = new ExperimentScenario();
            scenario.setCode(code);
            scenario.setName(name);
            scenario.setDescription(description);
            scenario.setDefaultLoadProfileId(defaultProfileId);
            scenario.setEnabled(true);
            return scenarioRepository.save(scenario);
        });
    }
}

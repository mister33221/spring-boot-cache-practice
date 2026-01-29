package com.example.cachelab.controller;

import com.example.cachelab.model.ExperimentScenario;
import com.example.cachelab.support.repo.ExperimentScenarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Scenarios", description = "實驗情境查詢")
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {
    private final ExperimentScenarioRepository scenarioRepository;

    public ScenarioController(ExperimentScenarioRepository scenarioRepository) {
        this.scenarioRepository = scenarioRepository;
    }

    @Operation(summary = "取得可用實驗情境")
    @GetMapping
    public List<ExperimentScenario> list() {
        return scenarioRepository.findAll();
    }
}

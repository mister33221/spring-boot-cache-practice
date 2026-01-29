package com.example.cachelab.controller;

import com.example.cachelab.model.Enums;
import com.example.cachelab.model.dto.ExperimentRunRequest;
import com.example.cachelab.model.dto.ObservationResultResponse;
import com.example.cachelab.service.ExperimentRunnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Experiments", description = "實驗執行相關 API")
@RestController
@RequestMapping("/api/experiments")
public class ExperimentController {
    private final ExperimentRunnerService experimentRunnerService;

    public ExperimentController(ExperimentRunnerService experimentRunnerService) {
        this.experimentRunnerService = experimentRunnerService;
    }

    @Operation(
            summary = "執行指定情境實驗",
            description = "情境代碼可用：PENETRATION、HOTSPOT_BREAKDOWN、AVALANCHE"
    )
    @PostMapping("/{scenarioCode}/run")
    public ObservationResultResponse run(
                                         @Parameter(
                                                 description = "情境代碼：PENETRATION、HOTSPOT_BREAKDOWN、AVALANCHE",
                                                 example = "PENETRATION"
                                         )
                                         @PathVariable String scenarioCode,
                                         @RequestBody ExperimentRunRequest request) {
        Enums.ScenarioCode code = Enums.ScenarioCode.valueOf(scenarioCode);
        return experimentRunnerService.runScenario(code, request);
    }
}

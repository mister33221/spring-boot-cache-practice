package com.example.cachelab.controller;

import com.example.cachelab.model.CacheStrategy;
import com.example.cachelab.support.repo.CacheStrategyRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Strategies", description = "策略清單")
@RestController
@RequestMapping("/api/strategies")
public class StrategyController {
    private final CacheStrategyRepository strategyRepository;

    public StrategyController(CacheStrategyRepository strategyRepository) {
        this.strategyRepository = strategyRepository;
    }

    @Operation(summary = "取得可用策略")
    @GetMapping
    public List<CacheStrategy> list() {
        return strategyRepository.findAll();
    }
}

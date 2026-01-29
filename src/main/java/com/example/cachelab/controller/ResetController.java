package com.example.cachelab.controller;

import com.example.cachelab.service.ResetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "Reset", description = "重設資料與快取狀態")
@RestController
@RequestMapping("/api/data")
public class ResetController {
    private final ResetService resetService;

    public ResetController(ResetService resetService) {
        this.resetService = resetService;
    }

    @Operation(summary = "重設實驗資料與快取狀態")
    @PostMapping("/reset")
    public Map<String, Object> reset() {
        resetService.resetAll();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "已重設資料與快取狀態");
        return result;
    }
}

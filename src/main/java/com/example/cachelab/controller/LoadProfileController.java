package com.example.cachelab.controller;

import com.example.cachelab.model.LoadProfile;
import com.example.cachelab.support.repo.LoadProfileRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Load Profiles", description = "負載設定")
@RestController
@RequestMapping("/api/load-profiles")
public class LoadProfileController {
    private final LoadProfileRepository loadProfileRepository;

    public LoadProfileController(LoadProfileRepository loadProfileRepository) {
        this.loadProfileRepository = loadProfileRepository;
    }

    @Operation(summary = "建立或更新負載設定")
    @PostMapping
    public LoadProfile upsert(@RequestBody LoadProfile profile) {
        return loadProfileRepository.save(profile);
    }
}

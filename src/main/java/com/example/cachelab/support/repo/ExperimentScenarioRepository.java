package com.example.cachelab.support.repo;

import com.example.cachelab.model.ExperimentScenario;
import com.example.cachelab.model.Enums;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExperimentScenarioRepository extends JpaRepository<ExperimentScenario, Long> {
    Optional<ExperimentScenario> findByCode(Enums.ScenarioCode code);
}

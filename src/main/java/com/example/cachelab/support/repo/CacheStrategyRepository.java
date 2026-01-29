package com.example.cachelab.support.repo;

import com.example.cachelab.model.CacheStrategy;
import com.example.cachelab.model.Enums;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CacheStrategyRepository extends JpaRepository<CacheStrategy, Long> {
    Optional<CacheStrategy> findByType(Enums.StrategyType type);
}

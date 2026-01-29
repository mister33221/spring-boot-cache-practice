package com.example.cachelab.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ExperimentScenario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Enums.ScenarioCode code;

    private String name;
    private String description;
    private Long defaultLoadProfileId;
    private boolean enabled;

    public Long getId() {
        return id;
    }

    public Enums.ScenarioCode getCode() {
        return code;
    }

    public void setCode(Enums.ScenarioCode code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getDefaultLoadProfileId() {
        return defaultLoadProfileId;
    }

    public void setDefaultLoadProfileId(Long defaultLoadProfileId) {
        this.defaultLoadProfileId = defaultLoadProfileId;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}

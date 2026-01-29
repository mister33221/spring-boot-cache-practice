# Tasks: 快取行為學習實驗專案

**Input**: Design documents from `/specs/001-cache-resilience-lab/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/, quickstart.md

**Tests**: 依憲章要求，每個實驗情境提供可重現測試。

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Single project**: `src/main/`, `src/test/` at repository root

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [x] T001 Initialize Spring Boot Maven project in pom.xml
- [x] T002 [P] Add Maven Wrapper scripts in ./mvnw and ./.mvn/wrapper/maven-wrapper.properties
- [x] T003 [P] Create main application class in src/main/java/com/example/cachelab/CacheLabApplication.java
- [x] T004 [P] Create application.yml with profiles, H2 config, cache defaults in src/main/resources/application.yml
- [x] T005 [P] Add basic README in README.md (繁體中文)

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**CRITICAL**: No user story work can begin until this phase is complete

- [x] T006 Add Swagger/OpenAPI config in src/main/java/com/example/cachelab/config/OpenApiConfig.java
- [x] T007 [P] Add Swagger UI smoke test in src/test/java/com/example/cachelab/integration/SwaggerUiTest.java
- [x] T008 Add global error handler in src/main/java/com/example/cachelab/support/ApiExceptionHandler.java
- [x] T009 Create enums in src/main/java/com/example/cachelab/model/Enums.java
- [x] T010 [P] Create entity ExperimentScenario in src/main/java/com/example/cachelab/model/ExperimentScenario.java
- [x] T011 [P] Create entity CacheStrategy in src/main/java/com/example/cachelab/model/CacheStrategy.java
- [x] T012 [P] Create entity LoadProfile in src/main/java/com/example/cachelab/model/LoadProfile.java
- [x] T013 [P] Create entity ObservationResult in src/main/java/com/example/cachelab/model/ObservationResult.java
- [x] T014 [P] Create entity DataItem in src/main/java/com/example/cachelab/model/DataItem.java
- [x] T015 [P] Create repository interfaces in src/main/java/com/example/cachelab/support/repo/ExperimentScenarioRepository.java
- [x] T016 [P] Create repository interfaces in src/main/java/com/example/cachelab/support/repo/CacheStrategyRepository.java
- [x] T017 [P] Create repository interfaces in src/main/java/com/example/cachelab/support/repo/LoadProfileRepository.java
- [x] T018 [P] Create repository interfaces in src/main/java/com/example/cachelab/support/repo/ObservationResultRepository.java
- [x] T019 [P] Create repository interfaces in src/main/java/com/example/cachelab/support/repo/DataItemRepository.java
- [x] T020 [P] Create API DTOs in src/main/java/com/example/cachelab/model/dto/ExperimentRunRequest.java
- [x] T021 [P] Create API DTOs in src/main/java/com/example/cachelab/model/dto/StrategyCompareRequest.java
- [x] T022 [P] Create API DTOs in src/main/java/com/example/cachelab/model/dto/ObservationResultResponse.java
- [x] T023 Implement metrics collector in src/main/java/com/example/cachelab/support/MetricsCollector.java
- [x] T024 Implement load generator with defaults in src/main/java/com/example/cachelab/support/LoadGenerator.java
- [x] T025 Implement summary formatter template in src/main/java/com/example/cachelab/support/SummaryFormatter.java
- [x] T026 Seed default scenarios/strategies in src/main/java/com/example/cachelab/support/DataSeeder.java
- [x] T027 Implement reset service in src/main/java/com/example/cachelab/service/ResetService.java
- [x] T028 Add reset API in src/main/java/com/example/cachelab/controller/ResetController.java
- [x] T029 [P] Add scenarios list API in src/main/java/com/example/cachelab/controller/ScenarioController.java
- [x] T030 [P] Add strategies list API in src/main/java/com/example/cachelab/controller/StrategyController.java
- [x] T031 [P] Add load profile upsert API in src/main/java/com/example/cachelab/controller/LoadProfileController.java

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - 快取穿透實驗 (Priority: P1) MVP

**Goal**: 重現快取穿透並比較空值快取/互斥鎖/限流三種策略效果

**Independent Test**: 透過 API 執行穿透情境並取得 JSON+摘要結果

### Tests for User Story 1

- [x] T032 [P] [US1] Write test and ensure failure for penetration run API in src/test/java/com/example/cachelab/integration/PenetrationRunTest.java

### Implementation for User Story 1

- [x] T033 [P] [US1] Implement PenetrationScenarioService in src/main/java/com/example/cachelab/service/PenetrationScenarioService.java
- [x] T034 [P] [US1] Implement null-value strategy in src/main/java/com/example/cachelab/service/penetration/NullValueStrategy.java
- [x] T035 [P] [US1] Implement mutex strategy in src/main/java/com/example/cachelab/service/penetration/MutexStrategy.java
- [x] T036 [P] [US1] Implement rate-limit strategy in src/main/java/com/example/cachelab/service/penetration/RateLimitStrategy.java
- [x] T037 [US1] Implement experiment runner in src/main/java/com/example/cachelab/service/ExperimentRunnerService.java
- [x] T038 [US1] Add run endpoint in src/main/java/com/example/cachelab/controller/ExperimentController.java
- [x] T039 [US1] Wire summary formatter into penetration result in src/main/java/com/example/cachelab/service/ExperimentRunnerService.java

**Checkpoint**: User Story 1 can run independently and produce results

---

## Phase 4: User Story 2 - 快取擊穿/雪崩實驗 (Priority: P2)

**Goal**: 重現擊穿與雪崩並可比較影響差異

**Independent Test**: 透過 API 啟動兩種情境並取得可比較指標

### Tests for User Story 2

- [x] T040 [P] [US2] Write test and ensure failure for breakdown run API in src/test/java/com/example/cachelab/integration/BreakdownRunTest.java
- [x] T041 [P] [US2] Write test and ensure failure for avalanche run API in src/test/java/com/example/cachelab/integration/AvalancheRunTest.java

### Implementation for User Story 2

- [x] T042 [P] [US2] Implement HotspotBreakdownScenarioService in src/main/java/com/example/cachelab/service/HotspotBreakdownScenarioService.java
- [x] T043 [P] [US2] Implement AvalancheScenarioService in src/main/java/com/example/cachelab/service/AvalancheScenarioService.java
- [x] T044 [US2] Extend ExperimentRunnerService for breakdown/avalanche in src/main/java/com/example/cachelab/service/ExperimentRunnerService.java
- [x] T045 [US2] Update ExperimentController for new scenarios in src/main/java/com/example/cachelab/controller/ExperimentController.java
- [x] T046 [US2] Wire summary formatter into breakdown/avalanche results in src/main/java/com/example/cachelab/service/ExperimentRunnerService.java

**Checkpoint**: User Stories 1 AND 2 can run independently

---

## Phase 5: User Story 3 - Cache Aside 與 Write Behind 策略比較 (Priority: P3)

**Goal**: 比較兩種策略在一致性與延遲上的差異

**Independent Test**: 在相同負載下完成策略比較並取得結果

### Tests for User Story 3

- [x] T047 [P] [US3] Write test and ensure failure for strategy compare API in src/test/java/com/example/cachelab/integration/StrategyCompareTest.java

### Implementation for User Story 3

- [x] T048 [P] [US3] Implement CacheAsideService in src/main/java/com/example/cachelab/service/CacheAsideService.java
- [x] T049 [P] [US3] Implement WriteBehindService in src/main/java/com/example/cachelab/service/WriteBehindService.java
- [x] T050 [US3] Implement compare API in src/main/java/com/example/cachelab/controller/StrategyCompareController.java
- [x] T051 [US3] Add data update simulation in src/main/java/com/example/cachelab/service/DataUpdateService.java
- [x] T052 [US3] Wire summary formatter into compare result in src/main/java/com/example/cachelab/controller/StrategyCompareController.java

**Checkpoint**: All user stories independently functional

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [x] T053 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/ExperimentController.java
- [x] T054 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/StrategyCompareController.java
- [x] T055 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/ScenarioController.java
- [x] T056 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/StrategyController.java
- [x] T057 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/LoadProfileController.java
- [x] T058 [P] Add Swagger annotations in src/main/java/com/example/cachelab/controller/ResetController.java
- [x] T059 Update quickstart docs in specs/001-cache-resilience-lab/quickstart.md

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2)
- **User Story 2 (P2)**: Can start after Foundational (Phase 2)
- **User Story 3 (P3)**: Can start after Foundational (Phase 2)

### Within Each User Story

- Tests MUST be written and FAIL before implementation
- Models before services
- Services before endpoints
- Core implementation before integration

### Parallel Opportunities

- T002, T003, T004, T005 can run in parallel
- T010, T011, T012, T013, T014 can run in parallel
- T015, T016, T017, T018, T019 can run in parallel
- T040, T041 can run in parallel
- T048, T049 can run in parallel

---

## Parallel Example: User Story 1

```bash
# Launch tests for User Story 1:
Task: "Write test and ensure failure for penetration run API in src/test/java/com/example/cachelab/integration/PenetrationRunTest.java"

# Launch strategies for User Story 1 together:
Task: "Implement null-value strategy in src/main/java/com/example/cachelab/service/penetration/NullValueStrategy.java"
Task: "Implement mutex strategy in src/main/java/com/example/cachelab/service/penetration/MutexStrategy.java"
Task: "Implement rate-limit strategy in src/main/java/com/example/cachelab/service/penetration/RateLimitStrategy.java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational
3. Complete Phase 3: User Story 1
4. STOP and validate User Story 1 independently

### Incremental Delivery

1. Foundation ready
2. Add User Story 1 -> Test -> Demo
3. Add User Story 2 -> Test -> Demo
4. Add User Story 3 -> Test -> Demo


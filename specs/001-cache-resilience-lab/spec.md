# Feature Specification: 快取行為學習實驗專案

**Feature Branch**: `001-cache-resilience-lab`  
**Created**: 2026-01-29  
**Status**: Draft  
**Input**: User description: "我要做一個spring boot 專案，可以用來測試、驗證、學習快取穿透/擊穿/雪崩、Cache Aside vs Write Behind"

## Clarifications

### Session 2026-01-29

- Q: 實驗結果輸出格式？A: JSON 結果 + 人類可讀摘要
- Q: 是否要內建負載產生器？A: 內建負載產生器（API 可觸發）
- Q: 快取穿透要示範哪些防護策略？A: 固定 3 種策略：空值快取、互斥鎖、限流
- Q: 是否需要驗證/授權？A: 不需要驗證（僅限本機/測試環境）
- Q: 實驗要用什麼方式觸發？A: 使用 API，搭配 Swagger

## User Scenarios & Testing *(mandatory)*

### User Story 1 - 快取穿透實驗 (Priority: P1)

學習者需要能在可控制的情境下，重現「大量查詢不存在資料」的快取穿透行為，
並觀察系統在不同防護策略下的差異。

**Why this priority**: 快取穿透是初學者最常見且影響最大的問題之一，必須先理解。

**Independent Test**: 以單一實驗流程重現穿透現象，並能在同一流程中驗證防護
策略是否有效降低穿透影響。

**Acceptance Scenarios**:

1. **Given** 已建立基準資料與觀測方式，**When** 使用者啟動穿透情境，
   **Then** 可以清楚看到穿透造成的行為差異。
2. **Given** 同一穿透情境，**When** 使用者切換不同防護策略，**Then**
   能比對策略效果並得到可解讀的差異結果。

---

### User Story 2 - 快取擊穿/雪崩實驗 (Priority: P2)

學習者需要能在可控制的情境下重現「熱點資料失效導致擊穿」與「大量
快取同時失效導致雪崩」兩種問題，並理解其影響與差異。

**Why this priority**: 這兩種問題常被混淆，透過並列實驗可建立清晰概念。

**Independent Test**: 以兩個獨立情境重現擊穿與雪崩，並能在相同觀測指標
下比較影響差異。

**Acceptance Scenarios**:

1. **Given** 熱點資料已被建立且具備失效條件，**When** 使用者啟動擊穿情境，
   **Then** 可以觀察到高集中度的壓力或延遲。
2. **Given** 多筆資料具備相近失效條件，**When** 使用者啟動雪崩情境，
   **Then** 可以觀察到大範圍失效造成的系統壓力。

---

### User Story 3 - Cache Aside 與 Write Behind 策略比較 (Priority: P3)

學習者需要能在相同資料與負載條件下，比較 Cache Aside 與 Write Behind
兩種策略的使用體驗、資料一致性與延遲差異。

**Why this priority**: 策略選擇會影響一致性與效能，需透過實驗理解取捨。

**Independent Test**: 在固定條件下切換策略並完成同一組驗證流程，
可以得到可比較的結果與觀察結論。

**Acceptance Scenarios**:

1. **Given** 已建立共同的資料與操作步驟，**When** 使用者切換策略進行測試，
   **Then** 能得到一致可重現的對照結果。
2. **Given** 發生資料更新行為，**When** 使用者比較策略差異，**Then**
   能理解資料新鮮度與延遲的取捨。

---

### Edge Cases

- 當資料集為空或全部不存在時，實驗是否仍可執行？
- 當觀測指標不足或未產生時，使用者如何判斷結果？
- 同時執行多個實驗流程時，是否會影響結果判讀？
- 使用者輸入不合理的負載參數時，系統如何回應？

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: 系統 MUST 提供可重現的穿透、擊穿、雪崩實驗情境。
- **FR-002**: 系統 MUST 允許使用者在相同條件下切換快取策略以比較差異。
- **FR-003**: 使用者 MUST 能取得每個實驗的觀測結果與可解讀的摘要。
- **FR-004**: 系統 MUST 提供清楚的操作步驟與驗證方式，讓學習者獨立完成實驗。
- **FR-005**: 系統 MUST 讓實驗條件可被重設，以確保可重複驗證。
- **FR-006**: 系統 MUST 明確界定每個實驗的目的、前置條件與預期行為。
- **FR-007**: 系統 MUST 提供 API 觸發實驗並提供 Swagger 文件。
- **FR-008**: 系統 MUST 明確標示僅供本機/測試環境使用，不提供驗證機制。
- **FR-009**: 系統 MUST 在穿透情境示範空值快取、互斥鎖、限流三種策略。
- **FR-010**: 系統 MUST 內建可由 API 觸發的負載產生器，且至少支援
  rps、durationSeconds、concurrency、hotspotRatio 四個參數，並提供預設值
  (rps=200, durationSeconds=30, concurrency=50, hotspotRatio=0.8)。
- **FR-011**: 系統 MUST 提供 JSON 結果與人類可讀摘要。
- **FR-012**: 人類可讀摘要 MUST 至少包含情境名稱、策略、負載設定、
  hit/miss、平均延遲、錯誤數與可重現提示。

### Key Entities *(include if feature involves data)*

- **實驗情境**: 代表穿透、擊穿、雪崩等不同問題的可執行流程與條件。
- **快取策略**: 代表 Cache Aside 與 Write Behind 等策略選項與其比較設定。
- **負載設定**: 代表使用者可調整的壓力或請求分布條件。
- **觀測結果**: 代表實驗過程中可讀取的指標或輸出摘要。
- **資料項目**: 代表可被查詢與更新的資料集合。

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 學習者可在 30 分鐘內完成 4 種實驗情境並取得結果。
- **SC-002**: 每個實驗至少提供 3 項可比較的觀測結果。
- **SC-003**: 80% 以上的學習者可依照文件完成策略比較並寫出差異結論。
- **SC-004**: 任一實驗可在相同條件下重複執行且結果趨勢一致。








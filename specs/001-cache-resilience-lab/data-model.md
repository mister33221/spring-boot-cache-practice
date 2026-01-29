# Data Model: 快取行為學習實驗專案

## 實體列表

### 實驗情境 (ExperimentScenario)
- 說明: 穿透/擊穿/雪崩/策略比較等實驗定義
- 欄位:
  - id: 唯一識別
  - code: 情境代碼 (e.g., PENETRATION, BREAKDOWN, AVALANCHE, STRATEGY_COMPARE)
  - name: 顯示名稱
  - description: 情境說明
  - defaultLoadProfileId: 預設負載設定
  - enabled: 是否啟用

### 快取策略 (CacheStrategy)
- 說明: Cache Aside / Write Behind 與穿透防護策略
- 欄位:
  - id: 唯一識別
  - type: 策略類型 (CACHE_ASIDE, WRITE_BEHIND, NULL_VALUE, MUTEX, RATE_LIMIT)
  - name: 顯示名稱
  - description: 策略說明
  - parameters: 參數 (TTL、上限等)

### 負載設定 (LoadProfile)
- 說明: 實驗負載與請求分布條件
- 欄位:
  - id: 唯一識別
  - rps: 每秒請求數
  - durationSeconds: 持續秒數
  - concurrency: 併發數
  - hotspotRatio: 熱點比例 (0~1)

### 觀測結果 (ObservationResult)
- 說明: 實驗執行後的可比較結果
- 欄位:
  - id: 唯一識別
  - scenarioId: 關聯實驗情境
  - strategyIds: 使用策略列表
  - startedAt: 開始時間
  - finishedAt: 結束時間
  - metrics: 指標 (hit/miss、平均延遲、錯誤數等)
  - summary: 人類可讀摘要

### 資料項目 (DataItem)
- 說明: 被查詢/更新的資料
- 欄位:
  - id: 唯一識別
  - payload: 測試內容
  - version: 版本號 (用於更新/一致性驗證)

## 關聯與約束

- ExperimentScenario 1..1 -> LoadProfile (預設)
- ObservationResult n..1 -> ExperimentScenario
- ObservationResult n..n -> CacheStrategy
- DataItem 可被多種策略讀寫與更新

## 狀態與生命周期

- ObservationResult: CREATED -> RUNNING -> COMPLETED/FAILED
- DataItem: ACTIVE -> UPDATED (以 version 增加代表更新)

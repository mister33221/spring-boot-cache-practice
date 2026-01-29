<!--
Sync Impact Report
- Version change: N/A -> 1.0.0
- Modified principles: N/A -> 新增 5 項核心原則
- Added sections: Core Principles, 技術與架構約束, 開發流程與品質門檻, Governance
- Removed sections: N/A
- Templates requiring updates: .specify/templates/plan-template.md (checked / no change),
  .specify/templates/spec-template.md (checked / no change),
  .specify/templates/tasks-template.md (checked / no change)
- Follow-up TODOs: TODO(RATIFICATION_DATE): 尚未提供初次採納日期
-->

# Spring Boot Cache 學習專案 Constitution

## Core Principles

### I. 學習導向最小實作 (Learning-First MVP)
每個 cache 範例或功能必須聚焦單一概念，避免過度設計。所有新增內容需
能獨立執行與理解，並可在 10 分鐘內完成基本操作與驗證。

### II. Cache 一致性與失效規則明確
所有 cache 必須明確定義資料來源 (source of truth)、key 生成規則、TTL、
eviction 策略與失效/更新機制。任何可能造成 stale 資料的行為必須被記錄
並在文件中說明允許的 staleness 範圍。

### III. 可觀察性與量測
所有 cache 行為必須可觀測：至少提供 hit/miss 計數、平均延遲或事件 log
之一。範例必須展示如何取得或觀察這些指標。

### IV. 測試優先且可重現
每個 cache 範例必須提供可重現的測試或驗證步驟 (unit 或 integration)。
測試需覆蓋 TTL 到期、失效、與常見錯誤情境 (例如序列化失敗或資料更新後
未正確刷新)。

### V. 語言一致性
所有 command 與專案文件必須使用繁體中文；軟體開發專有名詞可使用英文。
若需雙語註解，繁體中文必須在前。

## 技術與架構約束

- 專案以 Spring Boot 為核心，優先使用 Spring Cache abstraction 建模。
- 允許使用 in-memory cache (例如 Caffeine) 與外部 cache (例如 Redis)
  作為學習情境，但必須清楚標示適用場景與限制。
- 所有 cache 相關設定必須集中於 `application.yml` 或 profile 設定中，
  並在文件中說明。
- 不得快取敏感資料 (PII、密碼、token 等)。若範例需要，使用假資料。

## 開發流程與品質門檻

- 每個新範例必須包含：README 說明、執行步驟、驗證方式。
- 任何變更若影響 cache 行為，必須同步更新文件與測試。
- 所有範例需提供可重現的最小步驟，不得依賴外部隱性狀態。
- 若導入新套件或依賴，必須在文件中說明用途與替代方案。

## Governance

本憲章高於其他規範與模板；所有規格文件與實作必須符合本憲章。修訂流程
如下：

1. 提出變更原因、影響範圍與替代方案。
2. 依語意化版本 (Semantic Versioning) 規則更新版本：
   - MAJOR: 原則刪除或重大重定義
   - MINOR: 新增原則或新增強制性章節
   - PATCH: 文字澄清或非語意調整
3. 更新 `Last Amended` 日期並留下變更記錄。
4. 所有模板與文件需進行一致性檢查與同步更新。
5. 文件請使用zh-tw，請注意產出文件有沒有亂碼，要無BOM UTF-8編碼。

**Version**: 1.0.0 | **Ratified**: TODO(RATIFICATION_DATE): 尚未提供初次採納日期 | **Last Amended**: 2026-01-29

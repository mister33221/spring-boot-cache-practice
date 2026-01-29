# Research: 快取行為學習實驗專案

## Decision 1: 專案觸發方式
- Decision: 使用 REST API 觸發實驗，並提供 Swagger 文件
- Rationale: 便於學習者重複操作、比對結果，且教學成本最低
- Alternatives considered: CLI 腳本、簡易 Web UI

## Decision 2: 驗證/授權
- Decision: 不提供驗證機制（僅限本機/測試環境）
- Rationale: 降低學習門檻與複雜度
- Alternatives considered: API Key、Basic Auth

## Decision 3: 快取穿透防護策略範圍
- Decision: 固定示範空值快取、互斥鎖、限流三種策略
- Rationale: 三種策略涵蓋典型做法且可對比
- Alternatives considered: 讓使用者自行實作策略

## Decision 4: 負載產生方式
- Decision: 內建負載產生器，由 API 觸發
- Rationale: 確保可重現、降低外部工具依賴
- Alternatives considered: 僅提供 API，負載由外部工具產生

## Decision 5: 結果輸出格式
- Decision: JSON 結果 + 人類可讀摘要
- Rationale: 兼顧機器可解析與學習者閱讀
- Alternatives considered: 僅 JSON、僅文字摘要

## Decision 6: 技術堆疊與版本
- Decision: Java 17 (LTS) + Spring Boot 3.2.x (穩定版)
- Rationale: LTS 與穩定版組合較適合教學與長期維護
- Alternatives considered: Java 21、較新 Spring Boot 版本

## Decision 7: 資料存放
- Decision: 使用 H2 內嵌資料庫
- Rationale: 免安裝、適合本機/測試環境
- Alternatives considered: PostgreSQL、MySQL

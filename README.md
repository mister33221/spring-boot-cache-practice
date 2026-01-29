[![CI](https://github.com/mister33221/spring-boot-cache-practice/actions/workflows/ci.yml/badge.svg)](https://github.com/mister33221/spring-boot-cache-practice/actions/workflows/ci.yml)

# 快取行為學習實驗專案

本專案提供快取穿透/擊穿/雪崩實驗，以及 Cache Aside vs Write Behind 策略比較。
所有操作以 API 觸發，並提供 Swagger UI 方便驗證與學習。

## 快速開始

1. 啟動服務

```bash
./mvnw spring-boot:run
```

2. 開啟 Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

## 可用情境 (Scenario Codes)

- `PENETRATION`：快取穿透
- `HOTSPOT_BREAKDOWN`：快取擊穿（熱點失效）
- `AVALANCHE`：快取雪崩
- `STRATEGY_COMPARE`：策略比較（Cache Aside vs Write Behind，使用專用 API）

## 可用策略 (Strategy Types)

- `NULL_VALUE`：空值快取
- `MUTEX`：互斥鎖
- `RATE_LIMIT`：限流
- `CACHE_ASIDE`：Cache Aside
- `WRITE_BEHIND`：Write Behind

## 預設負載設定

- rps=200
- durationSeconds=30
- concurrency=50
- hotspotRatio=0.8

## API 使用方式

### 1) 查詢情境與策略清單

```bash
curl http://localhost:8080/api/scenarios
curl http://localhost:8080/api/strategies
```

### 2) 建立或更新負載設定

```bash
curl -X POST http://localhost:8080/api/load-profiles \
  -H "Content-Type: application/json" \
  -d '{"rps":300,"durationSeconds":20,"concurrency":40,"hotspotRatio":0.7}'
```

### 3) 執行指定情境實驗

**API**
```
POST /api/experiments/{scenarioCode}/run
```

**範例：快取穿透**
```bash
curl -X POST http://localhost:8080/api/experiments/PENETRATION/run \
  -H "Content-Type: application/json" \
  -d '{"strategyTypes":["NULL_VALUE","MUTEX","RATE_LIMIT"]}'
```

**範例：快取擊穿**
```bash
curl -X POST http://localhost:8080/api/experiments/HOTSPOT_BREAKDOWN/run \
  -H "Content-Type: application/json" \
  -d '{"strategyTypes":["MUTEX"]}'
```

**範例：快取雪崩**
```bash
curl -X POST http://localhost:8080/api/experiments/AVALANCHE/run \
  -H "Content-Type: application/json" \
  -d '{"strategyTypes":["RATE_LIMIT"]}'
```

**可選欄位**
- `loadProfileId`：指定負載設定 ID（不填則使用預設）

### 4) 比較 Cache Aside vs Write Behind

**API**
```
POST /api/experiments/compare
```

**範例**
```bash
curl -X POST http://localhost:8080/api/experiments/compare \
  -H "Content-Type: application/json" \
  -d '{"loadProfileId":1}'
```

### 5) 重設實驗資料與快取狀態

```bash
curl -X POST http://localhost:8080/api/data/reset
```

## 回應格式說明

所有實驗 API 回傳 JSON 結果與人類可讀摘要 `summary`，摘要至少包含：
- 情境名稱
- 策略
- 負載設定
- hit/miss
- 平均延遲
- 錯誤數
- 可重現提示

## 注意事項

- 僅供本機/測試環境使用
- 文件與指令皆使用繁體中文

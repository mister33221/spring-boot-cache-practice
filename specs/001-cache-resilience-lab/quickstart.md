# Quickstart: 快取行為學習實驗專案

## 目標

在本機啟動服務並透過 Swagger 操作實驗 API，重現快取穿透/擊穿/雪崩與
Cache Aside vs Write Behind 策略比較。

## 前置需求

- Java 17 (LTS)
- Maven (或使用專案內建的 Maven Wrapper)

## 啟動方式

1. 在專案根目錄執行：

```bash
./mvnw spring-boot:run
```

2. 服務啟動後，開啟 Swagger UI：

```text
http://localhost:8080/swagger-ui/index.html
```

## 基本流程

1. 取得可用情境：`GET /api/scenarios`
2. 建立或調整負載設定：`POST /api/load-profiles`
3. 執行穿透/擊穿/雪崩實驗：`POST /api/experiments/{scenarioCode}/run`
4. 比較策略：`POST /api/experiments/compare`
5. 重設資料與快取：`POST /api/data/reset`

## 驗證方式

- 觀察回應 JSON 中的 metrics 與 summary
- 切換不同策略或負載設定，確認差異可重現

## 預設負載設定

- rps=200
- durationSeconds=30
- concurrency=50
- hotspotRatio=0.8

## 注意事項

- 僅供本機/測試環境使用，無驗證機制
- 若需重跑實驗，請先呼叫重設 API

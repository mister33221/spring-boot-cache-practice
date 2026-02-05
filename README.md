# Spring Boot Cache Lab 學習指引

本專案是一個快取問題實驗平台，讓你用「實驗」的方式理解快取穿透、擊穿、雪崩等問題與解法。

---

## 快取三大問題詳解

### 1. 快取穿透 (Cache Penetration)

#### 意義
快取穿透是指**查詢一個不存在的資料**,由於快取中沒有該資料,每次請求都會穿透快取直接打到資料庫,導致快取形同虛設。

#### 發生原因
- 惡意攻擊:攻擊者故意查詢大量不存在的資料
- 業務邏輯錯誤:應用程式查詢了錯誤的 ID 或參數
- 資料已被刪除:查詢已刪除的資料,但快取未同步清除

#### 造成的結果
- **資料庫壓力暴增**:所有請求都直接打到資料庫
- **系統效能下降**:資料庫查詢速度遠慢於快取
- **可能導致資料庫崩潰**:在高併發情況下,資料庫可能無法承受
- **快取失去意義**:快取命中率極低

#### 解決方案

**1. 空值快取 (NULL_VALUE)**
- **原理**:將查詢結果為空的資料也快取起來,設定較短的過期時間
- **優點**:實作簡單,能有效防止相同查詢重複打到資料庫
- **缺點**:可能快取大量無用資料,佔用記憶體空間
- **適用場景**:查詢參數有限且可預測的情況

**2. 布隆過濾器 (Bloom Filter)**
- **原理**:在快取前加一層布隆過濾器,快速判斷資料是否存在
- **優點**:記憶體佔用小,查詢速度快
- **缺點**:存在誤判率(可能誤判存在),需要維護過濾器
- **適用場景**:資料量大且查詢頻繁的情況

**3. 參數驗證與限流 (RATE_LIMIT)**
- **原理**:對請求參數進行嚴格驗證,限制異常請求的頻率
- **優點**:能防止惡意攻擊
- **缺點**:可能影響正常使用者體驗
- **適用場景**:面對外部 API 或有安全風險的場景

---

### 2. 快取擊穿 (Cache Breakdown / Hotspot Breakdown)

#### 意義
快取擊穿是指**某個熱點資料**在快取過期的瞬間,有大量併發請求同時訪問該資料,導致這些請求全部打到資料庫。

#### 發生原因
- **熱點資料過期**:高頻訪問的資料快取到期
- **高併發訪問**:在快取失效的瞬間,大量請求同時湧入
- **快取未預熱**:系統啟動時,熱點資料尚未載入快取

#### 造成的結果
- **資料庫瞬間壓力激增**:大量請求同時查詢資料庫
- **系統延遲飆高**:資料庫回應變慢,影響整體效能
- **可能引發連鎖反應**:資料庫壓力過大可能導致其他服務受影響
- **使用者體驗下降**:請求回應時間變長

#### 解決方案

**1. 互斥鎖 (MUTEX)**
- **原理**:當快取失效時,只允許一個執行緒去查詢資料庫並重建快取,其他執行緒等待
- **優點**:能有效減少資料庫壓力,保證只有一次資料庫查詢
- **缺點**:等待的執行緒會阻塞,可能影響回應時間
- **適用場景**:熱點資料不多,且能接受短暫等待的情況

**2. 永不過期策略**
- **原理**:設定熱點資料永不過期,或在邏輯上設定過期時間,背景非同步更新
- **優點**:避免快取失效導致的併發問題
- **缺點**:需要額外的背景更新機制,資料可能短暫不一致
- **適用場景**:對資料即時性要求不高的熱點資料

**3. 提前更新快取**
- **原理**:在快取即將過期前,主動更新快取
- **優點**:避免快取失效
- **缺點**:需要預測快取過期時間,實作較複雜
- **適用場景**:可預測的熱點資料

---

### 3. 快取雪崩 (Cache Avalanche)

#### 意義
快取雪崩是指**大量快取資料在同一時間集體失效**,或**快取服務整個掛掉**,導致所有請求瞬間全部打到資料庫。

#### 發生原因
- **批次過期**:大量快取設定了相同的過期時間
- **快取服務故障**:Redis 等快取服務當機或重啟
- **網路問題**:快取服務與應用程式之間的網路中斷
- **記憶體不足**:快取服務記憶體耗盡,大量資料被驅逐

#### 造成的結果
- **資料庫瞬間崩潰**:所有請求同時打到資料庫,遠超負載能力
- **系統全面癱瘓**:資料庫崩潰導致整個系統無法服務
- **連鎖故障**:可能引發其他依賴服務的故障
- **恢復時間長**:系統崩潰後需要較長時間才能恢復

#### 解決方案

**1. 過期時間隨機化**
- **原理**:為每個快取設定隨機的過期時間,避免集體失效
- **優點**:實作簡單,能有效分散過期時間
- **缺點**:無法完全避免雪崩,只是降低機率
- **適用場景**:大部分快取場景的基本防護

**2. 多級快取架構**
- **原理**:使用本地快取 + 分散式快取的多級架構
- **優點**:即使分散式快取失效,本地快取仍可提供服務
- **缺點**:增加系統複雜度,需要處理快取一致性問題
- **適用場景**:對可用性要求極高的系統

**3. 限流降級 (RATE_LIMIT)**
- **原理**:當快取失效時,限制訪問資料庫的請求數量,超出部分直接返回降級資料
- **優點**:保護資料庫不被壓垮
- **缺點**:部分使用者請求會失敗或得到降級資料
- **適用場景**:高併發且能接受部分降級的場景

**4. 快取預熱**
- **原理**:系統啟動時,提前載入熱點資料到快取
- **優點**:避免冷啟動時的快取雪崩
- **缺點**:需要識別熱點資料,增加啟動時間
- **適用場景**:系統重啟或部署時的防護

**5. 快取高可用**
- **原理**:使用 Redis Cluster、Redis Sentinel 等高可用方案
- **優點**:提高快取服務的可用性
- **缺點**:增加運維複雜度和成本
- **適用場景**:對可用性要求高的生產環境

---

### 三者比較總結

| 問題類型 | 核心特徵 | 影響範圍 | 主要防護策略 |
|---------|---------|---------|-------------|
| **穿透** | 查詢不存在的資料 | 特定查詢 | 空值快取、布隆過濾器 |
| **擊穿** | 熱點資料過期 | 單一熱點 | 互斥鎖、永不過期 |
| **雪崩** | 大量快取同時失效 | 整個系統 | 隨機過期、限流降級、高可用 |

---

## 如何開始

### 1. 啟動專案

```bash
./mvnw spring-boot:run
# 或用 IDE 執行 src/main/java/com/example/cachelab/CacheLabApplication.java
```

啟動後，開啟 Swagger UI：
http://localhost:8080/swagger-ui.html

---

### 2. 建立負載設定（Load Profile）

用 Swagger UI 或 PowerShell 建立負載設定：

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/load-profiles" -Method Post -ContentType "application/json" -Body '{"rps":300,"durationSeconds":20,"concurrency":40,"hotspotRatio":0.7}'
```

記下回傳的 id（如 4），之後會用到。

---

### 3. 執行快取問題實驗

選擇你想要練習的情境與策略，並帶入剛剛的 loadProfileId。

#### 常見情境與策略對照表

| 問題類型         | API 路徑                                 | 可用策略 enum（strategyTypes）      |
|------------------|------------------------------------------|-------------------------------------|
| 穿透 PENETRATION | /api/experiments/PENETRATION/run         | NULL_VALUE, MUTEX, RATE_LIMIT       |
| 雪崩 AVALANCHE   | /api/experiments/AVALANCHE/run           | CACHE_ASIDE, WRITE_BEHIND           |
| 擊穿 BREAKDOWN   | /api/experiments/BREAKDOWN/run           | MUTEX, RATE_LIMIT                   |

> 策略名稱需全大寫，且必須是 enum 支援的值。

#### 範例：執行穿透問題實驗

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/experiments/PENETRATION/run" -Method Post -ContentType "application/json" -Body '{"strategyTypes":["NULL_VALUE"],"loadProfileId":4}'
```

---

### 4. 觀察與理解回傳結果

API 會回傳一份 JSON，內容如下：

```json
{
  "id": 1,
  "scenarioId": 1,
  "strategyIds": [1],
  "startedAt": "2026-02-02T16:07:36.716248400Z",
  "finishedAt": "2026-02-02T16:07:36.716248400Z",
  "metrics": {
    "rps": 300,
    "hit_rate": 0.717,
    "avg_latency_ms": 40.401,
    "miss_rate": 0.283,
    "error_count": 0
  },
  "summary": "..."
}
```

#### 各欄位意義

- `id`：這次實驗的唯一編號。
- `scenarioId`：情境編號。
- `strategyIds`：本次用到的策略 id。
- `startedAt` / `finishedAt`：實驗開始與結束時間。
- `metrics`：效能指標
  - `rps`：每秒請求數（你設定的負載）。
  - `hit_rate`：快取命中率（越高越好）。
  - `avg_latency_ms`：平均延遲（毫秒，越低越好）。
  - `miss_rate`：快取未命中率。
  - `error_count`：錯誤數量（0 代表沒錯誤）。
- `summary`：文字摘要，說明本次情境、策略、負載參數與指標結果，並給出提示。

---

## 學習建議

1. 先用單一策略觀察現象，再嘗試多策略組合。
2. 改變 rps、concurrency 等負載參數，觀察系統行為變化。
3. 比較沒用策略與有用策略時的 summary 差異。
4. 多做幾次實驗，觀察指標與 summary 的變化，理解每種快取問題的本質與解法。

---

如需更多範例或遇到問題，請參考 specs/001-cache-resilience-lab/quickstart.md 或詢問專案維護者。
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

**bash (Linux/macOS/Git Bash)**
```bash
curl -X POST http://localhost:8080/api/load-profiles \
  -H "Content-Type: application/json" \
  -d '{"rps":300,"durationSeconds":20,"concurrency":40,"hotspotRatio":0.7}'
```

**PowerShell**
```powershell
$body = @{ rps = 300; durationSeconds = 20; concurrency = 40; hotspotRatio = 0.7 } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/load-profiles" -ContentType "application/json" -Body $body
```

**PowerShell (curl.exe)**
```powershell
curl.exe -X POST "http://localhost:8080/api/load-profiles" -H "Content-Type: application/json" -d "{\"rps\":300,\"durationSeconds\":20,\"concurrency\":40,\"hotspotRatio\":0.7}"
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
```powershell
$body = @{ strategyTypes = @("NULL_VALUE","MUTEX","RATE_LIMIT") } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/experiments/PENETRATION/run" -ContentType "application/json" -Body $body
```

**範例：快取擊穿**
```bash
curl -X POST http://localhost:8080/api/experiments/HOTSPOT_BREAKDOWN/run \
  -H "Content-Type: application/json" \
  -d '{"strategyTypes":["MUTEX"]}'
```
```powershell
$body = @{ strategyTypes = @("MUTEX") } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/experiments/HOTSPOT_BREAKDOWN/run" -ContentType "application/json" -Body $body
```

**範例：快取雪崩**
```bash
curl -X POST http://localhost:8080/api/experiments/AVALANCHE/run \
  -H "Content-Type: application/json" \
  -d '{"strategyTypes":["RATE_LIMIT"]}'
```
```powershell
$body = @{ strategyTypes = @("RATE_LIMIT") } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/experiments/AVALANCHE/run" -ContentType "application/json" -Body $body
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
```powershell
$body = @{ loadProfileId = 1 } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/experiments/compare" -ContentType "application/json" -Body $body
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

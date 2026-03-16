# 會員系統階段二・Spring Boot 版

## 專案簡介
這個階段把會員系統從基礎 Java 專案，升級成 **Spring Boot REST API 專案**。目標是把原本的會員流程改造成可以透過 HTTP 請求操作的後端服務，並開始建立較完整的分層架構，例如 Controller、Service、DTO、Exception Handler 與 Security 設計基礎。

這一版的重點是：
- 把會員流程 API 化
- 建立後端分層結構
- 讓前端或其他系統可以透過 API 呼叫會員功能
- 為後續接上資料庫與權限控管做準備

---

## 階段目標
### 這一版要解決的問題
- 會員功能如何從本機互動流程改成 API
- 後端專案如何做分層
- Request 與 Response 如何整理
- 輸入驗證與錯誤訊息如何統一處理
- 如何為後續安全機制與資料庫設計留出擴充空間

---

## 核心功能
### 一般會員 API
- 註冊會員
- 會員登入
- 查詢會員資料
- 修改會員資料
- 修改密碼
- 停用自己的帳號

### 系統層能力
- 建立 Controller / Service 分工
- 建立 DTO 做請求與回應封裝
- 建立 Global Exception Handler 統一錯誤回應
- 建立基本專案結構與後端規格

---

## 專案重點
### 1. 從本地流程轉成 API 思維
這一版的核心不是只把原本程式搬到 Spring Boot，而是開始思考 API 設計，例如路由命名、請求格式、回應格式與狀態處理。

### 2. 建立可維護的分層架構
把功能拆成 Controller、Service、DTO、Model 等不同責任區塊，避免所有邏輯都塞在同一層。這樣後續接資料庫、加安全機制或改規則時會更好維護。

### 3. 為後續正式版鋪路
這一版是從 Java 練習專案，邁向真實後端專案的重要過渡。後續的 JPA + MySQL、JWT、權限管理與忘記密碼流程，都是在這個架構基礎上繼續擴充。

---

## 技術棧
- Java
- Spring Boot
- Spring Web
- Validation
- DTO 設計
- Global Exception Handler
- Maven

---

## 專案結構建議
```text
會員系統階段二_SPRINGBOOT/
  src/
    main/
      java/
        controller/
        service/
        dto/
        model/
        exception/
      resources/
        application.yml
  README.md
```

---

## 啟動方式
### 啟動前準備
- 安裝 JDK
- 安裝 Maven
- 確認 `application.yml` 設定正確

### 啟動指令
若專案使用 Maven，可在專案目錄執行：

```bash
mvn spring-boot:run
```

### 啟動後建議先測試
- 註冊 API
- 登入 API
- 查詢會員資料 API
- 修改會員資料 API

---

## API 設計方向
你可以在這個階段整理出類似下面的 API 結構：

### 會員相關
- `POST /api/members/register`
- `POST /api/members/login`
- `GET /api/members/me`
- `PUT /api/members/me/profile`
- `PATCH /api/members/me/password`
- `PATCH /api/members/me/deactivate`

這種命名方式的好處是，後續接入 Spring Security、JWT 與資料庫時，整體結構會比較穩定。

---

## 這一版可以怎麼介紹
### 1 分鐘介紹版本
這是會員系統的第二個階段，我把原本用 Java 撰寫的會員流程，改造成 Spring Boot REST API 專案，並加入 Controller、Service、DTO 與例外處理分層。這一版的重點是把會員註冊、登入、資料維護與停用流程 API 化，為後續接上 JPA、MySQL、JWT 驗證與角色權限控管打下基礎。

---

## 這一階段學到的事
- API 設計不只是功能能跑，還要考慮路由命名與資料格式
- 分層架構比單一檔案更容易擴充與維護
- DTO 與例外處理能提升 API 的一致性
- Spring Boot 讓會員系統更接近真實專案開發方式

---

## 可再擴充方向
- 接上 JPA 與 MySQL
- 實作 JWT 驗證
- 加入 Spring Security
- 補上管理員功能
- 加入忘記密碼與重設密碼
- 加入前端頁面串接

---

## 作品定位
這一版適合作為：
- Spring Boot 入門到實戰的展示作品
- API 分層設計與後端結構能力展示
- 從 Java 基礎版升級為 Web API 專案的過渡成果

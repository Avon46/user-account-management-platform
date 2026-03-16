# 使用者帳號管理平台

## 專案簡介
這是一個以 Spring Boot 開發的使用者帳號管理平台，聚焦在真實會員系統常見的帳號流程與權限控管。系統提供註冊、登入、JWT 驗證、個人資料管理、修改密碼、忘記密碼、重設密碼，以及管理員會員查詢與停用功能。

本專案由前後端兩部分組成：

- 後端：Spring Boot 會員 API
- 前端：HTML、CSS、JavaScript 靜態頁面

## 專案目標
本專案不只實作基本登入註冊，而是將會員系統中常見的核心流程完整串起來，包含：

- 會員註冊與登入
- JWT 身分驗證
- 查詢與修改自己的會員資料
- 修改自己的密碼
- 停用自己的帳號
- 忘記密碼與重設密碼流程
- 管理員會員查詢與停用功能
- 角色權限控管

## 技術棧
### 後端
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- MySQL
- Java Mail Sender
- Maven

### 前端
- HTML
- CSS
- JavaScript
- 靜態頁面部署
- Firebase Hosting 版本相容

## 系統角色
### USER
一般會員可使用以下功能：

- 註冊帳號
- 登入系統
- 查詢自己的會員資料
- 修改自己的會員資料
- 修改自己的密碼
- 停用自己的帳號
- 忘記密碼
- 使用重設密碼連結更新密碼

### ADMIN
管理員除具備一般會員能力外，還可使用以下功能：

- 查詢全部會員資料
- 查詢單一會員詳細資料
- 停用一般會員帳號

系統額外限制：

- 管理員不可停用自己
- 管理員不可停用其他管理員

## 核心功能
### 會員功能
- 使用者可透過姓名、Email、密碼、電話完成註冊
- 註冊成功後可使用 Email 與密碼登入，並取得 JWT Token
- 登入後可查詢自己的會員資料
- 會員可更新自己的姓名與電話
- 會員可驗證舊密碼後修改新密碼
- 會員可自行停用帳號

### 忘記密碼流程
- 使用者可輸入 Email 申請重設密碼
- 系統會產生重設密碼 Token 並寄送信件
- 使用者可透過信件中的連結進入前端頁面完成密碼重設
- Token 具備已使用與過期檢查機制

### 管理員功能
- 管理員可查詢全部會員
- 管理員可依 Email 查詢單一會員詳細資訊
- 管理員可停用一般會員帳號

## API 一覽
### 會員相關
- `POST /api/members/register`：註冊會員
- `POST /api/members/login`：會員登入
- `GET /api/members/me`：查詢自己的會員資料
- `PUT /api/members/me/profile`：修改自己的會員資料
- `PATCH /api/members/me/password`：修改自己的密碼
- `PATCH /api/members/me/deactivate`：停用自己的帳號

### 忘記密碼相關
- `POST /api/password/forgot`：申請重設密碼信
- `POST /api/password/reset`：使用 Token 重設密碼

### 管理員相關
- `GET /api/admin/members`：查詢全部會員
- `GET /api/admin/members/detail?email=...`：查詢單一會員
- `PATCH /api/admin/members/deactivate?email=...`：停用會員

## 安全設計重點
- 使用 Spring Security 建立無狀態驗證流程
- 使用 JWT 作為登入後身分驗證機制
- 使用 BCrypt 進行密碼雜湊，避免明文儲存
- 未登入或 Token 無效時回傳 401
- 權限不足時回傳 403
- 管理員功能統一限制在 `/api/admin/**`
- 忘記密碼流程具備 Token 已使用與過期檢查

## 資料模型
### Member
主要欄位包含：

- id
- name
- email
- password
- phone
- status
- role
- vipStatus

### PasswordResetToken
主要用途：

- 記錄重設密碼 Token
- 記錄對應 Email
- 記錄到期時間
- 記錄是否已使用

## 專案結構建議
建議整理為以下展示結構：

```text
user-account-platform/
  backend/
  frontend/
  README.md
```

目前展示時建議拆成：

- backend：Spring Boot 後端專案
- frontend：HTML、CSS、JavaScript 前端專案

## 環境需求
請先確認本機已安裝以下工具：

- Java
- Maven
- MySQL
- 瀏覽器
- VS Code 或 IntelliJ IDEA

## 後端啟動方式
### 1. 建立資料庫
先建立 MySQL 資料庫，例如：

```sql
CREATE DATABASE member_api_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 設定環境變數
請設定以下變數：

- PORT
- SPRING_DATASOURCE_URL
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD
- MAIL_HOST
- MAIL_PORT
- MAIL_USERNAME
- MAIL_PASSWORD
- JWT_SECRET
- JWT_EXPIRATION_MS
- APP_BASE_URL

可參考 `backend.env.example`。

### 3. 啟動專案
若使用 Maven：

```bash
mvn spring-boot:run
```

若專案內含 Maven Wrapper，也可使用：

```bash
./mvnw spring-boot:run
```

Windows：

```bash
mvnw.cmd spring-boot:run
```

### 4. 啟動確認
啟動成功後，後端預設運行於：

```text
http://localhost:8080
```

可先測試以下 API：

- `POST /api/members/register`
- `POST /api/members/login`

## 前端啟動方式
前端為靜態頁面，可使用 Live Server 或任意靜態伺服器啟動。

建議流程：

1. 進入前端專案資料夾
2. 確認 API base URL 指向本機後端
3. 使用 Live Server 開啟登入頁
4. 從登入、註冊、忘記密碼頁開始測試

若本機測試，建議前端網址使用：

```text
http://localhost:5500
```

因後端 CORS 已允許本機常見開發來源與 Firebase Hosting 網址。

## 環境變數說明
### 應用程式
- `PORT`：後端服務埠號，預設為 `8080`
- `APP_BASE_URL`：前端頁面基底網址，用於組合重設密碼連結，預設為 `http://localhost:5500`

### 資料庫
- `SPRING_DATASOURCE_URL`：MySQL 連線字串
- `SPRING_DATASOURCE_USERNAME`：MySQL 帳號
- `SPRING_DATASOURCE_PASSWORD`：MySQL 密碼

### JWT
- `JWT_SECRET`：JWT 簽章密鑰，建議至少 32 字元
- `JWT_EXPIRATION_MS`：JWT 有效時間，預設為 `86400000`

### Mail
- `MAIL_HOST`：SMTP 主機，預設為 `smtp.gmail.com`
- `MAIL_PORT`：SMTP 埠號，預設為 `587`
- `MAIL_USERNAME`：寄信用帳號
- `MAIL_PASSWORD`：寄信用密碼或應用程式密碼

## 預設管理員帳號
系統啟動後，若資料庫中尚未存在管理員帳號，會自動建立一組預設管理員：

```text
帳號：admin@example.com
密碼：admin1234
```

此設計有助於本機測試管理功能，但正式展示或部署時，建議改為環境變數或初始化資料腳本管理。

## Demo 建議流程
### 一般會員流程
1. 註冊新帳號
2. 使用新帳號登入
3. 查詢自己的會員資料
4. 修改自己的姓名與電話
5. 修改自己的密碼
6. 使用忘記密碼功能申請重設連結
7. 完成密碼重設並重新登入
8. 停用自己的帳號

### 管理員流程
1. 使用管理員帳號登入
2. 查詢全部會員
3. 查詢單一會員詳細資料
4. 停用一般會員帳號
5. 驗證被停用會員無法正常登入或操作

## 專案亮點
- 以 Spring Boot 與 Spring Security 建立完整會員系統後端
- 使用 JWT 完成登入後身分驗證與角色控管
- 使用 BCrypt 處理密碼雜湊，提高帳號安全性
- 實作忘記密碼與重設密碼流程，使系統更接近真實專案需求
- 將一般會員與管理員職責分離，清楚呈現權限設計
- 後端環境變數設計可支援本機與部署環境切換

## 可再補強的方向
- 管理員會員列表加入搜尋、分頁與排序
- 註冊後加入 Email 驗證流程
- 增加登入紀錄與操作紀錄
- 將重設密碼 Token 改為雜湊後儲存
- 補上單元測試與整合測試
- 將預設管理員帳號改為更安全的初始化方式

## 履歷可用描述
使用 Spring Boot、Spring Security、JPA、MySQL 開發使用者帳號管理平台，實作註冊、登入、JWT 驗證、個人資料管理、修改密碼、忘記密碼、重設密碼，以及管理員會員查詢與停用功能，並透過角色權限控管區分一般會員與管理員可用操作。

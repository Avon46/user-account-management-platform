# 使用者帳號管理平台

## 專案簡介
這是一個使用 Spring Boot 開發的使用者帳號管理平台，提供註冊、登入、JWT 驗證、個人資料管理、修改密碼、忘記密碼、重設密碼，以及管理員會員管理功能。

本專案包含兩個主要部分：

- 後端：Spring Boot 會員 API
- 前端：HTML、CSS、JavaScript 靜態頁面

## 專案定位
本專案的重點不是單純的登入功能，而是完整呈現真實會員系統常見的帳號流程與權限控管，包括：

- 會員註冊
- 會員登入
- 查詢自己的會員資料
- 修改自己的會員資料
- 修改自己的密碼
- 停用自己的帳號
- 忘記密碼
- 重設密碼
- 管理員查詢全部會員
- 管理員查詢單一會員
- 管理員停用會員
- 角色權限控管

## 技術棧
### 後端
- Java
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- Java Mail Sender
- Maven

### 前端
- HTML
- CSS
- JavaScript
- Firebase Hosting

## 系統角色
### USER
一般會員可以使用以下功能：

- 註冊
- 登入
- 查詢自己的資料
- 修改自己的資料
- 修改自己的密碼
- 停用自己的帳號
- 忘記密碼
- 重設密碼

### ADMIN
管理員除了具備一般會員能力外，還可以使用：

- 查詢全部會員
- 查詢單一會員
- 停用一般會員

## 專案結構建議
建議將目前作品整理成以下結構：

```text
user-account-platform/
  backend/
  frontend/
  README.md
```

### 你目前完整專案內對應的資料夾
#### 後端最終版
```text
會員系統三-一jap+mysql+springboot部屬版本/memberapi
```

#### 前端最終版
```text
會員系統四 html+css+js/member-frontend
```

## 目前已完成的後端 API
### 會員相關
| Method | Path | 說明 |
|---|---|---|
| POST | /api/members/register | 註冊會員 |
| POST | /api/members/login | 會員登入 |
| GET | /api/members/me | 查詢自己的會員資料 |
| PUT | /api/members/me/profile | 修改自己的會員資料 |
| PATCH | /api/members/me/password | 修改自己的密碼 |
| PATCH | /api/members/me/deactivate | 停用自己的帳號 |

### 忘記密碼相關
| Method | Path | 說明 |
|---|---|---|
| POST | /api/password/forgot | 寄出重設密碼信 |
| POST | /api/password/reset | 使用 token 重設密碼 |

### 管理員相關
| Method | Path | 說明 |
|---|---|---|
| GET | /api/admin/members | 查詢全部會員 |
| GET | /api/admin/members/detail?email=會員信箱 | 查詢單一會員 |
| PATCH | /api/admin/members/deactivate?email=會員信箱 | 停用會員 |

## 安全設計重點
本專案已實作以下安全與權限控制：

- 使用 BCrypt 進行密碼雜湊
- 使用 JWT 作為登入驗證機制
- API 採用 Stateless 驗證模式
- 未登入回傳 401
- 權限不足回傳 403
- 管理員路由限制在 /api/admin 開頭
- 管理員不可停用自己
- 管理員不可停用其他管理員

## 環境需求
請先確認本機已安裝以下工具：

- Java，版本請以 pom.xml 設定為準
- Maven，或直接使用專案內的 mvnw
- MySQL
- 瀏覽器
- VS Code 或 IntelliJ IDEA

## 後端啟動方式
### 1. 建立資料庫
請先建立一個 MySQL 資料庫，例如：

```sql
CREATE DATABASE member_api_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 設定環境變數
請建立 `.env` 或直接在系統環境變數中設定以下項目：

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

可以直接參考同目錄的 `backend.env.example`。

### 3. 啟動 Spring Boot
在後端根目錄執行：

```bash
./mvnw spring-boot:run
```

Windows 可使用：

```bash
mvnw.cmd spring-boot:run
```

如果你本機已安裝 Maven，也可以使用：

```bash
mvn spring-boot:run
```

### 4. 啟動後檢查
啟動成功後，後端預設會在以下位置運行：

```text
http://localhost:8080
```

你可以先測試以下 API：

```text
POST /api/members/register
POST /api/members/login
```

## 前端啟動方式
### 前端主要頁面
依檔名判斷，前端主要頁面包含：

- public/login.html
- public/register.html
- public/me.html
- public/edit-profile.html
- public/change-password.html
- public/forgot-password.html
- public/reset-password.html
- public/admin-members.html

### 本機啟動方式
建議使用 VS Code 的 Live Server 啟動 `public` 目錄。

### 建議操作步驟
1. 開啟前端資料夾 `member-frontend`
2. 進入 `public` 目錄
3. 使用 Live Server 開啟 `login.html` 或 `index.html`
4. 確認前端 API 位址有指向本機後端

### 前端 API 設定
前端設定檔依檔名判斷位於：

```text
public/js/config.js
public/js/api.js
```

請確認前端呼叫的 API base URL 指向：

```text
http://localhost:8080
```

如果你的前端目前打到正式站網址，請先改回本機後端再測試。

## 後端環境變數說明
| 變數名稱 | 用途 | 建議本機值 |
|---|---|---|
| PORT | 後端服務埠號 | 8080 |
| SPRING_DATASOURCE_URL | MySQL 連線字串 | jdbc:mysql://127.0.0.1:3306/member_api_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Taipei&characterEncoding=utf8 |
| SPRING_DATASOURCE_USERNAME | 資料庫帳號 | root |
| SPRING_DATASOURCE_PASSWORD | 資料庫密碼 | 你的 MySQL 密碼 |
| MAIL_HOST | SMTP 主機 | smtp.gmail.com |
| MAIL_PORT | SMTP 埠號 | 587 |
| MAIL_USERNAME | 寄信帳號 | 你的 Gmail |
| MAIL_PASSWORD | 寄信密碼或應用程式密碼 | 你的 Gmail 應用程式密碼 |
| JWT_SECRET | JWT 簽章密鑰 | 請設為至少 32 字元 |
| JWT_EXPIRATION_MS | JWT 有效時間毫秒數 | 86400000 |
| APP_BASE_URL | 重設密碼頁面基底網址 | http://localhost:5500 |

## 預設管理員帳號
依目前後端程式邏輯，系統啟動後會自動建立一組預設管理員：

```text
帳號：admin@example.com
密碼：admin1234
```

建議未來改為環境變數或 seed script 管理，避免將管理員帳密直接寫死在程式內。

## Demo 建議流程
面試或展示時，可依照下列流程操作：

1. 註冊新帳號
2. 使用新帳號登入
3. 查詢自己的會員資料
4. 修改自己的姓名與電話
5. 修改自己的密碼
6. 送出忘記密碼申請
7. 從信件連結進入重設密碼頁面
8. 使用管理員帳號登入
9. 查詢全部會員
10. 查詢單一會員
11. 停用一般會員

## 資料表概要
### members
主要欄位包含：

- id
- name
- email
- password
- phone
- status
- role
- vip_status

### password_reset_tokens
主要欄位包含：

- id
- email
- token
- expires_at
- used
- created_at
- used_at

## 專案亮點
- 從會員註冊到忘記密碼，具備完整帳號流程
- 使用 Spring Security 與 JWT 建立登入驗證機制
- 使用 JPA 與 MySQL 管理資料持久化
- 具備 USER 與 ADMIN 角色權限控管
- 前端已搭配靜態頁面完成主要互動畫面
- 已考慮部署與跨網域設定，包含 Firebase Hosting 與後端 CORS 白名單

## 後續可補強方向
如果要把作品再提升一級，建議優先補這些：

1. 管理員會員列表搜尋
2. 管理員會員列表分頁
3. password reset token 改為 hash 儲存
4. 管理員初始化改為環境變數或 seed script
5. 補 API 測試與單元測試
6. 補畫面截圖與架構圖

## 已知注意事項
- 密碼重設信功能需要正確的 SMTP 帳號與密碼
- APP_BASE_URL 需要對應到前端 reset-password.html 所在位置
- 若前端無法呼叫後端，請優先檢查 CORS 白名單與前端 API base URL
- 若使用 Gmail，通常需要使用應用程式密碼而不是一般登入密碼

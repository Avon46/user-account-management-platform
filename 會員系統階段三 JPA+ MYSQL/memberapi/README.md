# 會員系統階段三・JPA + MySQL 版

## 專案簡介
這個階段是會員系統的重要升級版本，將原本的 Spring Boot API 專案進一步接上 **JPA 與 MySQL**，讓會員資料、密碼重設資訊與角色狀態可以正式持久化。這一版也開始具備更完整的商業系統雛型，包括 JWT 驗證、會員角色區分、管理員功能、忘記密碼與重設密碼流程。

相較於前兩個階段，這一版更接近實際後端專案，因為它不只處理畫面或流程，還開始處理：
- 資料表設計
- ORM 映射
- 權限控管
- 安全性
- Mail 流程
- 管理員後台邏輯

---

## 專案目標
### 這一版要解決的問題
- 會員資料如何持久化到資料庫
- 如何透過 JPA 管理會員與密碼重設資料
- 如何用 JWT 進行登入後驗證
- 如何區分 USER 與 ADMIN 的可用功能
- 如何補上忘記密碼與重設密碼流程
- 如何讓專案更接近正式可展示版本

---

## 技術棧
- Java
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- Java Mail Sender
- Maven

---

## 系統角色
### USER
- 註冊帳號
- 登入系統
- 查詢自己的會員資料
- 修改自己的會員資料
- 修改自己的密碼
- 申請忘記密碼
- 使用重設連結更新密碼
- 停用自己的帳號

### ADMIN
- 查詢全部會員資料
- 查詢單一會員詳細資料
- 停用一般會員帳號
- 系統限制管理員不可停用自己，也不可停用其他管理員

---

## 核心功能
### 會員功能
- `POST /api/members/register`
- `POST /api/members/login`
- `GET /api/members/me`
- `PUT /api/members/me/profile`
- `PATCH /api/members/me/password`
- `PATCH /api/members/me/deactivate`

### 管理員功能
- `GET /api/admin/members`
- `GET /api/admin/members/detail?email=...`
- `PATCH /api/admin/members/deactivate?email=...`

### 密碼重設功能
- `POST /api/password/forgot`
- `POST /api/password/reset`

---

## 資料模型
### members
主要欄位包含：
- id
- name
- email
- password
- phone
- status
- role
- vipStatus

### password_reset_tokens
主要欄位包含：
- id
- email
- token
- expiresAt
- used

---

## 安全性設計
### 已完成
- 使用 BCrypt 進行密碼雜湊
- 使用 JWT 進行無狀態驗證
- 透過 Spring Security 限制管理員 API 僅 ADMIN 可使用
- 未登入時回傳 401
- 權限不足時回傳 403
- 忘記密碼連結具有效期與一次性使用限制

### 現行設計說明
- JWT 內容包含會員 email、role、status
- 系統允許前端透過 Bearer Token 存取登入後 API
- 管理員帳號會在啟動時建立預設資料，方便本機測試

---

## 專案結構
```text
會員系統階段三_JPA+MYSQL/
  src/
    main/
      java/
        config/
        controller/
        dto/
        exception/
        model/
        repository/
        security/
        service/
      resources/
        application.yml
  README.md
```

---

## 啟動方式
### 環境需求
- JDK 17 或相容版本
- Maven
- MySQL
- 可用的信箱帳號與 SMTP 設定

### 必要環境變數
- `PORT`
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `MAIL_HOST`
- `MAIL_PORT`
- `MAIL_USERNAME`
- `MAIL_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MS`
- `APP_BASE_URL`

### application.yml 預設方向
- 資料庫預設使用 MySQL
- JPA `ddl-auto` 為 `update`
- Mail 預設使用 Gmail SMTP
- `APP_BASE_URL` 會用於組合重設密碼頁面連結

### 啟動指令
```bash
mvn spring-boot:run
```

---

## Demo 流程建議
### 一般會員流程
1. 註冊帳號
2. 登入系統
3. 查詢自己的會員資料
4. 修改自己的資料
5. 修改自己的密碼
6. 申請忘記密碼
7. 透過信件中的連結重設密碼

### 管理員流程
1. 使用預設管理員登入
2. 查詢全部會員
3. 查詢單一會員資料
4. 停用一般會員
5. 驗證停用會員無法正常使用

---

## 這一版可以怎麼介紹
### 1 分鐘介紹版本
這是我的會員系統第三階段，我把原本的 Spring Boot API 專案接上 JPA 與 MySQL，讓會員資料與密碼重設資料可以正式持久化，並加入 Spring Security、JWT 驗證、角色權限控管、管理員功能與忘記密碼流程。這一版已經接近可展示的後端作品，能夠反映我在分層架構、資料表設計與會員安全流程上的實作能力。

---

## 專案亮點
- 已從單純流程練習升級到可持久化後端系統
- 會員、管理員、密碼重設三條流程都有實作
- 分層清楚，包含 controller、service、repository、security
- 具備 JWT 與角色權限控管
- 已考慮停用會員、錯誤回應與 Mail 流程

---

## 可再補強方向
- 管理員會員列表加入搜尋與分頁
- 將重設密碼 token 改成 hash 儲存
- 將預設管理員帳密改成環境變數或 seed 資料
- 補上 Email 驗證流程
- 增加登入紀錄與操作紀錄
- 補上單元測試與整合測試

---

## 作品定位
這一版適合作為：
- 會員系統主作品的核心後端版本
- Spring Boot + JPA + Security 實戰展示
- 面試時說明資料庫、權限、安全性與流程完整度的代表作品

# 備品管理システム (device-management)

社内の備品の予約・管理を行うWebアプリケーションです。

## 🛠 使用技術 (Tech Stack)

* **バックエンド**: Java 17 / Spring Boot / MyBatis
* **フロントエンド**: HTML5 / CSS3(Bootstrap 5)/ Thymeleaf
* **データベース**: MySQL 8.0
* **インフラ・環境構築**: Docker / Docker Compose
* **ツール**: Git / GitHub / Docker Desktop(WSL2)

## ✨ 主な機能

* **ユーザー管理機能** (管理者権限によるユーザー作成・一覧)
* **備品管理機能** (備品の登録・編集・削除・一覧表示)
* **予約機能** (備品の予約・カレンダー表示・予約キャンセル)

## 🚀 開発環境の起動方法 (Docker)

### 前提条件
* Docker / Docker Compose がインストールされていること

### 起動手順

1. リポジトリのクローン
   ```bash
   git clone [https://github.com/maru-55/device-management.git](https://github.com/maru-55/device-management.git)
   cd device-management
   ```
2. データベース（MySQL）コンテナの起動
   ```bash
   docker-compose up -d
   ```
3. アプリケーションの起動  
IntelliJ IDEA などの IDE で本プロジェクトを開き、`DeviceManagementApplication.java`を実行します。  
または、ターミナルで以下のコマンドを実行します。
    ```bash
    ./gradlew bootRun
    ```
4. ブラウザでアクセス  
`http://localhost:8080` にアクセスします。

## 🔑 テスト用ログイン情報

動作確認の際は、以下のアカウントをご利用ください。

* **管理者アカウント**
    * ユーザー名: `admin`
    * パスワード: `password1234`

* **一般ユーザーアカウント**
    * ユーザー名: `user`
    * パスワード: `password1234`

※ 初期データとして登録されているアカウントのパスワードは、すべて `password1234` に統一しています。  
※ 新規ユーザー登録を行った場合は、登録時に設定したパスワードでログインできます。  

## 補足
- パスワード変更、ユーザー削除機能は現在未実装
- カレンダー内の表示は改善予定


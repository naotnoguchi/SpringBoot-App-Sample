## 概要

このリポジトリは、Kotlin / Spring Boot 3 を用いて実装されたバックエンド API アプリケーションです。  
ユーザー、質問、回答、スキル、フォロー・メッセージなどを扱う Q&A / ナレッジ共有プラットフォームを想定した RESTful API を提供します。

主な機能は以下の通りです。

- ユーザー登録・プロフィール管理
- 質問の投稿・更新・閲覧・公開 / 非公開制御
- 回答の投稿・閲覧・「いいね」
- 質問カテゴリ / サブカテゴリによる分類
- 質問のブックマーク
- ユーザー同士のフォロー / フォロー解除・フォローステータス確認
- フォローしているユーザー同士のメッセージ送受信
- ユーザーのキャリア・スキル情報の管理

## 技術スタック

- **言語**: Kotlin
- **フレームワーク**: Spring Boot 3.2.3
  - `spring-boot-starter-web` (REST API)
  - `spring-boot-starter-data-jpa` (DB 永続化)
  - `spring-boot-starter-security` (認証・認可)
  - `spring-boot-starter-actuator` (ヘルスチェック等)
- **ビルドツール**: Gradle Kotlin DSL (`build.gradle.kts`)
- **実行環境**: Java 21
- **DB**: PostgreSQL
- **認証 / 認可**:
  - Firebase / Auth0 を用いた JWT ベースの認可
  - `FirebaseTokenFilter` によるトークン検証
- **その他ライブラリ**:
  - Jackson Kotlin モジュール
  - Hibernate Validator
  - Firebase Admin SDK
  - Auth0 Java ライブラリ

## ディレクトリ構成（抜粋）

- `src/main/kotlin/jp/naotnoguchi/np01`
  - `controller` … REST コントローラ（`UserController`, `QuestionController`, `AnswerController` など）
  - `service` … ドメインロジック・ユースケース
  - `persistence` … Spring Data JPA リポジトリ、検索用 Specification
  - `model` … エンティティクラス（`User`, `Question`, `Answer`, `Skill` など）
  - `dto` … API 応答・リクエスト用 DTO と変換クラス
  - `security` … Spring Security 設定・JWT/Firebase 連携
  - `config` … アプリケーション共通設定（`RestTemplate` など）
- `src/main/resources`
  - `application.yml` … DB 接続設定、OAuth2/JWT 設定、ログ設定
  - `schema.sql` / `data.sql` … 初期スキーマとサンプルデータ
  - `requests.http` … ローカル開発用の HTTP リクエストサンプル

## 主な機能一覧

- **ユーザー管理**
  - ユーザー一覧取得: `GET /users`
  - ログイン中ユーザー情報取得: `GET /users/me`
  - Firebase UID を用いたユーザー登録: `POST /users`
  - 自身のプロフィール更新: `PATCH /users/me`
  - 退会（自分の削除）: `DELETE /users/me`
  - ユーザー名からプロフィール取得: `GET /users/{username}`
  - プロフィール画像 URL 更新: `PATCH /users/me/profile-image`
  - 自身 / 任意ユーザーのキャリア・スキル情報取得

- **質問 / 回答**
  - 質問検索（カテゴリ・サブカテゴリ・ステータス・ページング）: `GET /questions`
  - 質問詳細取得（公開範囲チェックあり）: `GET /questions/{questionId}`
  - 質問作成: `POST /questions`
  - 質問更新: `PATCH /questions/{questionId}`
  - 質問ステータス更新（例: OPEN / ANSWERED など）: `PATCH /questions/{id}/status`
  - 質問の公開 / 非公開切替: `PATCH /questions/{id}/visible`
  - 質問に紐づく回答一覧取得: `GET /questions/{questionId}/answers`
  - 質問への回答投稿: `POST /questions/{questionId}/answers`

- **カテゴリ / タグ**
  - 質問カテゴリ + サブカテゴリ一覧取得: `GET /question-categories`
  - ハッシュタグによる質問の分類（サービス層で管理）

- **ブックマーク**
  - 質問のブックマーク登録: `POST /questions/{questionId}/bookmarks`
  - 質問のブックマーク解除: `DELETE /questions/{questionId}/bookmarks`
  - ログインユーザーのブックマーク一覧取得: `GET /users/me/bookmarks`
  - 特定質問がブックマーク済みか判定: `GET /questions/{questionId}/bookmark-status`

- **フォロー / メッセージ**
  - ユーザーをフォロー / フォロー解除:  
    - `POST /users/{username}/follows`  
    - `DELETE /users/{username}/follows`
  - フォローステータス確認: `GET /users/{username}/follows/status`
  - 自分 / 任意ユーザーのフォロー一覧・フォロワー一覧取得
  - フォロー関係にあるユーザーとのメッセージ送信 / 会話取得

- **回答への「いいね」**
  - いいね付与: `POST /answers/{answerId}/likes`
  - いいね解除: `DELETE /answers/{answerId}/likes`

## セキュリティ / 認証

- 全ての `POST`, `PUT`, `PATCH`, `DELETE` リクエストは認証が必要です。  
  （`SecurityConfig` にて、これら HTTP メソッドを認証必須に設定）
- `FirebaseTokenFilter` により、リクエストヘッダの `Authorization: Bearer <token>` を検証し、  
  ログインユーザー情報をコンテキストに設定します。
- JWT の `issuer-uri` などは `application.yml` で設定されています。

## ローカル開発 / 実行方法

前提:
- Java 21 がインストール済み
- PostgreSQL がローカルで起動しており、`application.yml` の設定に沿った接続が可能
  - デフォルト: `jdbc:postgresql://localhost:5432/postgres` / ユーザー `postgres` / パスワード `password`

### 1. 依存関係の取得

プロジェクトルートで以下を実行します。

```bash
./gradlew clean build
```

### 2. アプリケーションの起動

```bash
./gradlew bootRun
```

デフォルトでは `http://localhost:8080` で起動します。

### 3. HTTP クライアントからの動作確認

- `src/main/resources/requests.http` に、Auth0 経由でトークンを取得し、  
  API を呼び出すためのサンプルリクエストが定義されています。
- IntelliJ IDEA / VS Code の HTTP クライアント機能などから実行可能です。

## 注意事項

- `application.yml` や `requests.http` には、開発用のクライアント ID / シークレット / トークンなどの値が含まれています。  
  実運用環境では、これらの情報は必ず環境変数やシークレットマネージャなどで安全に管理してください。
- この README はコードベースから読み取れる情報をもとに作成しています。  
  実際のプロダクト要件に応じて、機能概要や利用手順を適宜追記・修正してください。


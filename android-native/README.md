# PawDay Android 最新版

今回のAPKのビルド元です。既存の android/ は以前の版として維持しています。

- applicationId: com.phocorin.pawday
- versionCode: 2
- versionName: 0.2.0-debug
- Android 8.0以降
- 家族間同期なし、端末内保存
- 食事・水・おしっこ・うんち・散歩の個別回数、＋／−、自由項目、予定編集・繰り返し・終日、支出、チャート、日本語／英語、写真保存

JDK 17とAndroid SDK 35を準備して、local.propertiesにSDKの場所を設定し、このディレクトリで `gradlew.bat assembleDebug testDebugUnitTest lintDebug` を実行してください。

作業ディレクトリ直下では `node test-pawday-native-latest.cjs` と `node test-pawday-custom-care.cjs` を実行できます。

実機での起動・写真選択・通知到達・共有・旧APKからの更新は未確認です。実機テスト完了を意味しません。

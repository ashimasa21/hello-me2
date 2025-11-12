# hello-me2

これはサンプルの Java (Maven) プロジェクトです。

要約:
- ビルドツール: Maven
- Javaバージョン: 1.8 (プロジェクトをローカルの Java 1.8 で動作するように設定しました)

ビルドと実行:

Windows PowerShell の場合:

```powershell
mvn -DskipTests package
java -cp target\hello-me2-0.1.0-SNAPSHOT.jar com.example.hellome.App
```

テスト実行:

```powershell
mvn test
```

必要に応じて、Gradleや別のJavaバージョンに変更できます。希望があれば教えてください。

## Testing — Stubs vs Mocks (チュートリアル)

このリポジトリには、スタブ（Stub）とモック（Mock）の違いを学ぶための最小サンプルテストが含まれています。

主なファイル:
- `src/main/java/com/example/hellome/User.java` — サンプルのドメインオブジェクト
- `src/main/java/com/example/hellome/UserRepository.java` — リポジトリのインターフェース（依存）
- `src/main/java/com/example/hellome/UserService.java` — テスト対象のサービス
- `src/test/java/com/example/hellome/UserServiceStubTest.java` — スタブを使ったテスト（振る舞い重視）
- `src/test/java/com/example/hellome/UserServiceMockTest.java` — Mockito を使ったモック/検証（インタラクション重視）

何を学べるか:
- スタブはテスト内でシンプルな実装を用意して固定の戻り値や保存の効果を検証する。外部要素に依存しない簡潔な振る舞いテスト向け。
- モックは Mockito などで依存を置き換え、振る舞いを動的に定義したり呼び出し（回数・引数）を検証する。インタラクションの確認に向く。

実行方法（PowerShell）:
```powershell
# 全テスト
mvn test

# 個別テストを実行（例: モック版のテストだけ）
mvn -Dtest=UserServiceMockTest test

# スタブ版のテストだけ
mvn -Dtest=UserServiceStubTest test
```

設計のヒント:
- 値オブジェクトに等価性（`equals` / `hashCode`）を実装すると、Mockito の `verify(repository).save(new User(...))` のような直接比較が可能になります。
- ただし、インタラクション中心のテストは実装に依存しやすく、リファクタで壊れやすい点に注意してください。

参考: `UserServiceMockTest` では `ArgumentCaptor` を使って `save` に渡されたオブジェクトの中身を検証するパターンを採用しています（これは `equals` 未実装でも確実に検証できるため、テストの堅牢性を高めます）。

もし掘り下げたいトピックがあれば、次のいずれかを実演します:
- Mockito の `spy` / `doThrow` / `times(n)` 検証
- `Answer` を使った動的なスタブ振る舞い
- `equals` / `hashCode` を追加してテストを簡潔にする
- GitHub Actions で CI を回して `mvn test` を自動化する

ご希望を教えてください。

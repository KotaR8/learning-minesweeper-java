# このプロジェクトで使っているJavaの基礎

[← READMEに戻る](../README.md)

| 基礎 | 使っている場所 |
|---|---|
| 変数・型・演算子 | 座標 `y`、`x`、地雷数 `count` |
| 条件分岐 | `open` の判定、勝ち負け、操作の分岐 |
| 繰り返し | 盤面の走査、ゲームのループ、`continue` |
| 2次元配列 | `Cell[][] cells` |
| 配列（オブジェクトの配列） | `Unit[] units`、`Difficulty.values()` |
| メソッド（引数・戻り値） | `open`、`isCleared`、`isInside`、`canSelect` |
| クラス・インスタンス・コンストラクタ | `Cell`、`Board` |
| 入出力 | `Scanner`、`System.out` |
| 乱数 | `Random` による地雷配置、ユニットのランダム選択 |
| 再帰 | `floodOpen` |
| パッケージ | `minesweeper` |
| カプセル化 | `Cell`、`Board`、`Unit` の `private` フィールドと getter |
| 継承・`super` | `Worker`、`HeavyMachine`、`Drone` が `Unit` を継承 |
| 抽象クラス・抽象メソッド | `Unit`、`act`、`canSelect` |
| オーバーライド | `act`、`canSelect`、`flag`（インタフェースの実装も含む） |
| 多態性 | `Unit unit = units[u - 1];` で種類ごとの動きを呼び分ける。`GameView` の型で、表示の担当を呼び分ける |
| `protected` | `Unit` の `consumeUse`、`openRandomSafeCells`、`touches` |
| `enum`（値を持つもの） | `Difficulty`、`ActionResult` |
| `enum`（値を持たないもの）と `switch` | `GameState`、`ConsoleView` の `showActionResult` |
| インタフェース | `Flagger`（旗を立てる能力）、`GameView`（表示と入力の約束） |
| `instanceof` とキャスト | `Game` で、ユニットが `Flagger` かを調べて変換する |
| 役割ごとのクラス分け（責務の分離） | `Main`（起動）、`Game`（進行）、`ConsoleView`（表示）、`Board`（盤面） |
| 部品を外から渡す | `new Game(view)`（`Main` が表示の担当を渡す） |
| `static` とインスタンスの使い分け | `main` は `static`、`Game` は `new` して `start()` を呼ぶ |
| 例外処理 | `ConsoleView.readInt` の `try-catch`、`Board` のコンストラクタの `throw` |
| 終わらない繰り返し | `while (true)` を `return` で抜ける（`readInt`） |
| `ArrayList` | `Unit.openRandomSafeCells` の候補マスの一覧（`add`、拡張 `for`、`Collections.shuffle`） |
| `static final`（定数） | `ConsoleView` の `SYMBOL_MINE`、`SYMBOL_ZERO`、`SYMBOL_FLAG`、`SYMBOL_HIDDEN` |

次の基礎は、今後取り入れる予定です（[拡張・モードのアイデア](ideas.md)を参照）。

ファイル入出力

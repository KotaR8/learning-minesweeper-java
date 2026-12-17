# クラス図（バージョンごとの変化）

[← READMEに戻る](../README.md)

バージョンごとにプロジェクトを保存してあるので、**段階ごとのクラス図**で、作りが育っていく様子を見られるようにしました。図は、GitHub上で表示される Mermaid 形式です。

## 図の読み方

| 記号 | 意味 |
|---|---|
| `A <\|-- B` | `B` は `A` を継承する（`A` が親） |
| `A <\|.. B` | `B` は `A`（インタフェース）を実装する |
| `A --> B` | `A` は `B` を使う（持っている） |
| `A ..> B` | `A` は `B` に依存する（引数や戻り値で使う） |
| `A *-- B` | `A` は `B` を部品として持つ |
| `+` / `-` / `#` | `public` / `private` / `protected` |

## v1：基本版（ステップ0〜13）

`Main` に進行を書き、`Board` と `Cell` で盤面を作った形です。フィールドは外から直接さわれます（`+`）。`cells` は `Cell` の2次元配列です。

```mermaid
classDiagram
    class Main
    class Board {
        +cells
        +rows
        +cols
        +Board(int rows, int cols, int mineCount)
        +open(int y, int x) boolean
        +toggleFlag(int y, int x)
        +isCleared() boolean
        +print()
        +printAnswer()
    }
    class Cell {
        +boolean mine
        +boolean opened
        +boolean flagged
        +int adjacentMines
    }
    Main --> Board : 使う
    Board "1" *-- "多数" Cell
```

## v2：カプセル化（ステップ14〜17）

フィールドを `private` にして、読むためのメソッド（getter）と、ルールを守るメソッド（`open`、`toggleFlag`）を `Cell` に持たせました。`Board` には、`isInside`、`getCell`、`allMinesFlagged` などが加わっています。

```mermaid
classDiagram
    class Main
    class Board {
        -cells
        -rows
        -cols
        +Board(int rows, int cols, int mineCount)
        +getRows() int
        +getCols() int
        +getCell(int y, int x) Cell
        +isInside(int y, int x) boolean
        +open(int y, int x) boolean
        +toggleFlag(int y, int x)
        +isCleared() boolean
        +allMinesFlagged() boolean
        +print()
        +printAnswer()
    }
    class Cell {
        -boolean mine
        -boolean opened
        -boolean flagged
        -int adjacentMines
        +isMine() boolean
        +isOpened() boolean
        +isFlagged() boolean
        +getAdjacentMines() int
        +setMine()
        +setAdjacentMines(int n)
        +open() boolean
        +toggleFlag() boolean
    }
    Main --> Board : 使う
    Board "1" *-- "多数" Cell
```

## v3：難易度選択（ステップ18）

`enum` の `Difficulty` が加わりました。`Board` と `Cell` は、v2と同じです（図では中身を省略しています）。

```mermaid
classDiagram
    class Main
    class Board
    class Cell
    class Difficulty {
        <<enumeration>>
        EASY
        NORMAL
        HARD
        +getLabel() String
        +getRows() int
        +getCols() int
        +getMines() int
    }
    Main --> Difficulty : 難易度を選ぶ
    Main --> Board : 使う
    Board "1" *-- "多数" Cell
```

## v4：ユニット（ステップ19〜21）

抽象クラス `Unit` と、継承した3つの子クラスが加わりました。`Main` は、`Unit` の型で3種類を同じように扱います（多態性）。`Board` に加わったメソッドだけを載せています。

```mermaid
classDiagram
    class Main
    class Board {
        +openStartArea()
        +getCell(int y, int x) Cell
    }
    class Cell
    class Unit {
        <<abstract>>
        -name
        -usesLeft
        +getName() String
        +getUsesLeft() int
        +hasUsesLeft() boolean
        #consumeUse()
        +act(Board board, int y, int x)* boolean
        +canSelect(Board board, int y, int x)* boolean
        +canFlag() boolean
        +flag(Board board, int y, int x) boolean
        #openRandomSafeCells(Board board, int cy, int cx, int radius, int count)
    }
    class Worker
    class HeavyMachine
    class Drone
    Main --> Board : 使う
    Main --> Unit : 3種類を使う
    Board "1" *-- "多数" Cell
    Unit <|-- Worker
    Unit <|-- HeavyMachine
    Unit <|-- Drone
    Unit ..> Board : 操作する
```

## v5：構造の整理（ステップ22〜27）

役割ごとにクラスを分けた、現在の形です。

- `Main` は起動だけになり、進行は `Game` が担当します。
- 表示と入力は `GameView`（インタフェース）にまとめ、`ConsoleView` が実装します。`Game` は約束の型だけを知っています。
- `Flagger`（インタフェース）を、旗を立てられる `Worker` だけが実装します。
- 操作の結果は `ActionResult`（`enum`）で返し、メッセージは `ConsoleView` が出します。

```mermaid
classDiagram
    class Main
    class Game {
        -view
        -board
        -units
        -state
        -turns
        +Game(GameView view)
        +start()
        -playTurn()
        -judge(ActionResult result)
    }
    class GameView {
        <<interface>>
        +readInt(String prompt) int
        +close()
        +showMessage(String message)
        +showDifficultyMenu(all)
        +showUnits(units)
        +showBoard(Board board)
        +showAnswer(Board board)
        +showActionResult(ActionResult result)
    }
    class ConsoleView
    class GameState {
        <<enumeration>>
        PLAYING
        CLEARED
        LOST
    }
    class ActionResult {
        <<enumeration>>
        SUCCESS
        MINE_HIT
        EXPLODED
        OUT_OF_BOARD
        ALREADY_OPENED
        FLAGGED
        CANNOT_FLAG_OPENED
        +isAccepted() boolean
        +isFatal() boolean
    }
    class Board
    class Cell
    class Unit {
        <<abstract>>
        +act(Board board, int y, int x)* ActionResult
        +canSelect(Board board, int y, int x)* boolean
    }
    class Flagger {
        <<interface>>
        +flag(Board board, int y, int x) ActionResult
    }
    class Worker
    class HeavyMachine
    class Drone
    Main --> Game : 起動する
    Game --> GameView : 表示と入力を任せる
    GameView <|.. ConsoleView
    Game --> Board
    Game --> Unit : 3種類を持つ
    Game --> GameState
    Board "1" *-- "多数" Cell
    Unit <|-- Worker
    Unit <|-- HeavyMachine
    Unit <|-- Drone
    Flagger <|.. Worker
    Board ..> ActionResult : 結果を返す
    Unit ..> ActionResult : 結果を返す
    ConsoleView ..> Board : 読むだけ
```

`ConsoleView` から `Cell`、`Unit`、`Difficulty` などへの、表示のための依存は、図が見にくくなるので省略しています。

## 変化のまとめ

| 段階 | クラスの数 | 大きな変化 |
|---|---|---|
| v1 | 3 | 基本のゲームが動く。`Main` に進行がある |
| v2 | 3 | カプセル化。ルールを `Cell` が守る |
| v3 | 4 | `enum` で難易度を管理 |
| v4 | 8 | 継承と多態性でユニットを作り分ける |
| v5 | 14 | 役割ごとに分離。インタフェースと `enum` で整理 |

例外処理（ステップ28）、`ArrayList` への置き換え（ステップ29）、定数の整理（ステップ30）は、クラスの構成を変えないので、図は v5 のままです。

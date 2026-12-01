//Difficulty と同じ、値を持つ enum の形です。メッセージの文は enum に持たせません。
//表示の担当は ConsoleView だからです。

package minesweeper;

public enum ActionResult {
    SUCCESS(true, false),              // 成功
    MINE_HIT(true, true),              // 地雷を開いた
    EXPLODED(true, true),              // 重機が爆発した
    OUT_OF_BOARD(false, false),        // 盤面の外
    ALREADY_OPENED(false, false),      // すでに開いている
    FLAGGED(false, false),             // 旗があって開けない
    CANNOT_FLAG_OPENED(false, false);  // 開いたマスには旗を立てられない

    private final boolean accepted;   // 操作が受け付けられたか（使用回数・ターンを消費するか）
    private final boolean fatal;      // ゲームオーバーになる結果か

    ActionResult(boolean accepted, boolean fatal) {
        this.accepted = accepted;
        this.fatal = fatal;
    }

    public boolean isAccepted() { return accepted; }
    public boolean isFatal() { return fatal; }
}

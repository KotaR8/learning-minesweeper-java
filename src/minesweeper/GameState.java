/*なぜ enum のほうがよいのか
・勝ちか負けかが、1つの変数で分かる：boolean gameOver は、「終わったか」しか分かりません。
　勝ち負けを区別したいとき、別の変数が必要になります。
・意味が名前で読める：state == GameState.PLAYING と書けば、数字や true / false より、
　読むだけで意味が分かります。
・状態が増えても対応しやすい：たとえば PAUSED（一時停止）を足したいとき、enum に1行足すだけで済みます。
*/

package minesweeper;

public enum GameState {

	PLAYING,   // プレイ中
    CLEARED,   // クリア
    LOST       // 負け
    
}

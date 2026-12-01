package minesweeper;

public interface GameView {
	// 入力
    int readInt(String prompt);
    void close();

    // 表示
    void showMessage(String message);
    void showDifficultyMenu(Difficulty[] all);
    void showUnits(Unit[] units);
    void showBoard(Board board);
    void showAnswer(Board board);
    void showActionResult(ActionResult result);

}

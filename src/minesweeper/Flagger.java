package minesweeper;

public interface Flagger {
	 // 旗を立てる（または外す）。地雷を踏んだら true を返す
	ActionResult flag(Board board, int y, int x);
}

package minesweeper;

public class Cell {
	boolean mine;        // 地雷かどうか
    boolean opened;      // 開かれているか
    boolean flagged;     //旗が立っているか
    int adjacentMines;   // 周囲の地雷数

}

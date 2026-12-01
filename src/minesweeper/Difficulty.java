package minesweeper;

public enum Difficulty {

	EASY("やさしい", 5, 5, 3),
    NORMAL("ふつう", 9, 9, 10),
    HARD("むずかしい", 16, 16, 40);

    private final String label;
    private final int rows;
    private final int cols;
    private final int mines;

    Difficulty(String label, int rows, int cols, int mines) {
        this.label = label;
        this.rows = rows;
        this.cols = cols;
        this.mines = mines;
    }

    public String getLabel() { return label; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getMines() { return mines; }
    
}

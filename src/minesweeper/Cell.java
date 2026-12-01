 //カプセル化　
    //cells[y][x].opened = true; のように、外から直接書き換えられる状態から
    //これを private にして、ルールを持ち主の Cell 自身に守らせる
    //Board 側は、c.mine を c.isMine() に、c.opened = true を c.open() に、というように書き換えます。
    //「旗のマスは開けない」というルールが Cell の中に入るので、どこから呼んでも破られません。
    //まず Cell を上のコードに置き換えると、Board でコンパイルエラーがたくさん出る。
    //その1つずつが、書き換える場所の一覧になる。→この方法は初心者には思いつかなかった！便利だし漏れがない。
package minesweeper;

public class Cell {
    private boolean mine;
    private boolean opened;
    private boolean flagged;
    private int adjacentMines;
    
    //getter
    public boolean isMine() { return mine; } //戻りがbooleanだからgetじゃなくてis
    public boolean isOpened() { return opened; }
    public boolean isFlagged() { return flagged; }
    public int getAdjacentMines() { return adjacentMines; }
    
    //setter
    public void setMine() { mine = true; }
    public void setAdjacentMines(int n) { adjacentMines = n; }

    
    // 開く。旗があるか、すでに開いているなら開けない
    public boolean open() {
        if (opened || flagged) {
            return false;
        }
        opened = true;
        return true;
    }

    // 旗の切り替え。開いているマスには立てられない
    public boolean toggleFlag() {
        if (opened) {
            return false;
        }
        flagged = !flagged;
        return true;
    }
}

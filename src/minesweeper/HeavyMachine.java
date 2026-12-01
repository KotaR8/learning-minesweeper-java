package minesweeper;

public class HeavyMachine extends Unit {

    public HeavyMachine() {
        super("重機", 5);
    }
    
    // 開いたマス、または旗に接していて、まだ開いていないマスを選べる
    @Override
    public boolean canSelect(Board board, int y, int x) {
        Cell target = board.getCell(y, x);
        if (target == null || target.isOpened()) {
            return false;
        }
        return touches(board, y, x, true);
    }

    // 選んだマス (cy, cx) を含む周囲8マスに、間違った旗（地雷でないマスの旗）があるか
    private boolean touchesWrongFlag(Board board, int cy, int cx) {
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
               
                Cell c = board.getCell(cy + dy, cx + dx);   // 盤面の外なら null
                if (c != null && c.isFlagged() && !c.isMine()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean act(Board board, int y, int x) {
        consumeUse();

        if (touchesWrongFlag(board, y, x)) {
            System.out.println("旗の位置が間違っていました。重機が爆発しました");
            return true;   // ゲームオーバー
        }

        openRandomSafeCells(board, y, x, 1, 3);
        return false;
    }
     
    
 }

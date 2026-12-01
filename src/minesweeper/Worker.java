package minesweeper;

public class Worker extends Unit {

    public Worker() {
        super("作業員", 20);   // 使用回数は多い
    }
    
    // 開いたマスに接していて、まだ開いていないマスだけ選べる
    @Override
    public boolean canSelect(Board board, int y, int x) {
        Cell target = board.getCell(y, x);
        if (target == null || target.isOpened()) {
            return false;
        }
        return touches(board, y, x, false);
    }

    // 1マスを開く
    @Override
    public boolean act(Board board, int y, int x) {
        consumeUse();
        return board.open(y, x);
    }

    // 旗を立てる・外す（作業員だけができる）
    @Override
    public boolean canFlag() {
        return true;
    }
    @Override
    public boolean flag(Board board, int y, int x) {
        consumeUse();
        board.toggleFlag(y, x);
        return false;
    }

}

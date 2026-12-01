package minesweeper;

public class Drone extends Unit {

    public Drone() {
        super("ドローン", 2);   // 使用回数は最も少ない
    }

    // 盤面の中なら、どこでも選べる
    @Override
    public boolean canSelect(Board board, int y, int x) {
        return board.isInside(y, x);
    }

    @Override
    public ActionResult act(Board board, int y, int x) {
        consumeUse();
        openRandomSafeCells(board, y, x, 2, 5);
        return ActionResult.SUCCESS;
    }
}

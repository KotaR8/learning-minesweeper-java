package minesweeper;

public class Worker extends Unit implements Flagger {

    public Worker() {
        super("作業員", 5);   // 使用回数は多い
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
    public ActionResult act(Board board, int y, int x) {
        ActionResult result = board.open(y, x);
        if (result.isAccepted()) {
            consumeUse();   // 受け付けられたときだけ、使用回数を減らす
        }
        return result;
    }

    @Override
    public ActionResult flag(Board board, int y, int x) {
        ActionResult result = board.toggleFlag(y, x);
        if (result.isAccepted()) {
            consumeUse();
        }
        return result;
    }
    
    
	/* 旗を立てる・外す（作業員だけができる）
	@Override
	public boolean canFlag() {
	    return true;
	}
	@Override
	public boolean flag(Board board, int y, int x) {
	    consumeUse();
	    board.toggleFlag(y, x);
	    return false;
	}*/

}

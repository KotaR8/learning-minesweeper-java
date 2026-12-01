package minesweeper;

import java.util.ArrayList;
import java.util.Collections;

public abstract class Unit {
    private final String name;
    private int usesLeft;   // 残りの使用回数

    public Unit(String name, int uses) {
        this.name = name;
        this.usesLeft = uses;
    }

    public String getName() {
        return name;
    }

    public int getUsesLeft() {
        return usesLeft;
    }

    public boolean hasUsesLeft() {
        return usesLeft > 0;
    }

    
    // 使用回数を1減らす（子クラスだけが呼べる）
    protected void consumeUse() {
        usesLeft--;
    }
 // 選んだマスを、今の盤面の状態で選べるか（子クラスごとに条件が違う）
    public abstract boolean canSelect(Board board, int y, int x);

    // (y, x) の周囲8マスに、開いたマス（includeFlagged が true なら旗のマスも）があるか
    protected boolean touches(Board board, int y, int x, boolean includeFlagged) {
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                if (dy == 0 && dx == 0) {
                    continue;
                }
                Cell c = board.getCell(y + dy, x + dx);   // 盤面の外なら null
                if (c == null) {
                    continue;
                }
                if (c.isOpened()) {
                    return true;
                }
                if (includeFlagged && c.isFlagged()) {
                    return true;
                }
            }
        }
        return false;
    }
    // 行動する。地雷を踏んだら true を返す（子クラスごとに中身が違う）
    public abstract ActionResult act(Board board, int y, int x);
    
	/* インターフェースへ移動
	 *  旗を立てられるか（基本はできない。できるユニットだけ true にする）
	public boolean canFlag() {
	    return false;
	}
	
	// 旗を立てる。基本はできない（できるユニットだけ上書きする）
	public boolean flag(Board board, int y, int x) {
	    System.out.println(name + "は旗を立てられません");
	    return false;
	}*/
    
    // 中心 (cy, cx) から radius の範囲で、安全なマスをランダムに count 個開ける
    protected void openRandomSafeCells(Board board, int cy, int cx, int radius, int count) {
    	ArrayList<int[]> candidates = new ArrayList<>();   // 候補の一覧

    	/* ArrayListを使う前
    	 * int size = (radius * 2 + 1) * (radius * 2 + 1);
		int[] ys = new int[size];
		int[] xs = new int[size];
		int n = 0;   // 候補のマスの数
		*/
        // 候補を集める：地雷でなく、開いていなくて、旗もないマス
        for (int y = cy - radius; y <= cy + radius; y++) {
            for (int x = cx - radius; x <= cx + radius; x++) {
                Cell c = board.getCell(y, x);   // 盤面の外なら null
                if (c != null && !c.isMine() && !c.isOpened() && !c.isFlagged()) {
                	candidates.add(new int[] { y, x });   // 候補を足す
                	/*ys[n] = y;
					xs[n] = x;
					n++;*/
                }
            }
        }
        
        Collections.shuffle(candidates);   // ランダムに並べ替える

        int opened = 0;
        for (int[] pos : candidates) {
            if (opened >= count) {
                break;
            }
            if (!board.getCell(pos[0], pos[1]).isOpened()) {   // 連鎖で開いていたら飛ばす
                board.open(pos[0], pos[1]);
                opened++;
                
        /*Random random = new Random();
        int opened = 0;
        while (opened < count && n > 0) {
            int i = random.nextInt(n);
            int y = ys[i];
            int x = xs[i];

            // 選んだ候補を外す（最後の候補を、空いた場所に持ってくる）
            ys[i] = ys[n - 1];
            xs[i] = xs[n - 1];
            n--;
*/
            // 連鎖オープンですでに開いていたら飛ばす
            //if (!board.getCell(y, x).isOpened()) {
              //board.open(y, x);
               // opened++;
            }
        }
    }
}

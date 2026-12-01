/*【カプセル化の前】
Board が Cell の中身を直接書き換える
  c.opened = true;          ← Board が勝手に変更
  c.flagged = !c.flagged;   ← 「旗があったら開けない」というルールは Board が守る

【カプセル化のあと】
Board は Cell に「お願い」する。Cell が自分でルールを守って変更する
  c.open();                 ← 旗があるか、すでに開いているかは Cell が判断
  c.toggleFlag();           ← 開いているマスには立てない、は Cell が判断
  
  読む場合は、private の値を取り出すために getter を通すだけ。
  開く・旗のように「してはいけない場合」があるものは、条件を Cell に持たせるのが、カプセル化の目的。
*/
  //Board の cells、rows、cols も private にして、必要なものだけ getter を用意する。

package minesweeper;

import java.util.Random;

public class Board {
	    
	    // private にする
	    private Cell[][] cells;   
	    private int rows;
	    private int cols;
        
	    //getter
	    public int getRows() {
	        return rows;
	    }

	    public int getCols() {
	        return cols;
	    }

	    // 指定した位置のマスを返す（盤面の外なら null）拡張用
	    public Cell getCell(int y, int x) {
	        if (!isInside(y, x)) {
	            return null;
	        }
	        return cells[y][x];
	    }

    
    // コンストラクタ：盤面を作ってすぐ使える状態にする
    public Board(int rows, int cols, int mineCount) { //行、列、地雷数をMainで入れる
    	 if (mineCount >= rows * cols) { //例外処理　地雷の数がマスの数以上だと、永遠に止まらなくなる
             throw new IllegalArgumentException("地雷の数は、マスの数より少なくしてください");
         }
        this.rows = rows; //行
        this.cols = cols; //列
        this.cells = new Cell[rows][cols];//2次元配列　指定された配列の数で「空の箱」を作る。中身はまだ null

         for (int y = 0; y < rows; y++) {//行（縦）を上から順に見る
            for (int x = 0; x < cols; x++) {//列（横）を左から順に見る
                cells[y][x] = new Cell();//[0][0]からCellメソッドを読んでインスタンス化（マスを作る）
            }
    }

        
			Random random = new Random();//newで乱数JavaAPIRandomを読んでるがimport 使ってるから省略できる
				//java.util.Random random = new java.util.Random(); 
			int placed = 0; // 置いた地雷の数、初期値は0
				
				
				while (placed < mineCount) { //置いた数が地雷数より少なければ
				    int y = random.nextInt(rows); //行をランダムで選ぶ
				    int x = random.nextInt(cols); //列をランダムで選ぶ
				    
				    if (!cells[y][x].isMine()) { //読む→getter
				        cells[y][x].setMine() ; //最初の設定→setter
				        placed++; //置いた時だけ1カウント
				    }
				}

    
    countAdjacentMines();  // 地雷を置き終わったあとに数える
   }
    
    // 盤面からはみ出てないかの判定が各所にあったのをメソッド追加でまとめる
    public boolean isInside(int y, int x) { //(y, x) が盤面の内側なら true
        return y >= 0 && y < rows && x >= 0 && x < cols;
    }
    
 // スタート地点：周囲に地雷がないマスをランダムに探して開く（連鎖で広がる）
    public void openStartArea() {
        Random random = new Random();

        // まず、周囲の地雷が0のマスを探す
        for (int i = 0; i < 1000; i++) {
            int y = random.nextInt(rows);
            int x = random.nextInt(cols);
            Cell c = cells[y][x];
            if (!c.isMine() && c.getAdjacentMines() == 0) {
                open(y, x);
                return;
            }
        }

        // 見つからなければ、地雷でないマスを開ける
        for (int i = 0; i < 1000; i++) {
            int y = random.nextInt(rows);
            int x = random.nextInt(cols);
            if (!cells[y][x].isMine()) {
                open(y, x);
                return;
            }
        }
    }
    
   // 全マスについて、周囲8マスの地雷数を数えて adjacentMines に入れる
    void countAdjacentMines() {
		for (int y = 0; y < rows; y++) { //どのマスの
			for (int x = 0; x < cols; x++) { //

				int count = 0;

				// 周囲8マスを調べる（dy, dx は「ずれ」）
				for (int dy = -1; dy <= 1; dy++) {
					for (int dx = -1; dx <= 1; dx++) {

						if (dy == 0 && dx == 0) {
							continue; //繰り返し　 自分自身は数えない
						}

						int ny = y + dy; // 調べるマスの行
						int nx = x + dx; // 調べるマスの列

						if (isInside(ny, nx) && cells[ny][nx].isMine()) {
							count++;
						}

					}
				}

				cells[y][x].setAdjacentMines(count); //最初の設定→setter
			}
		}
	}

  

    
    
    // 条件分岐　マスを開く。地雷を開いてしまったら true、それ以外は false を返す
    public ActionResult  open(int y, int x) {
    	
        // 1. 盤面の外ならなにもしない
    	if (!isInside(y, x)) { //！マークを忘れると内側判定になるから注意
    		return ActionResult.OUT_OF_BOARD;
    	}

        Cell c = cells[y][x];

        // 2. すでに開いているならなにもしない
        if (c.isOpened()) {
        	return ActionResult.ALREADY_OPENED;
        }
        
       // 3.旗が立っているなら何もしない
        if (c.isFlagged()) {
        	return ActionResult.FLAGGED;
        }
        
       //連鎖に対応
        if (c.isMine()) {
        	c.open();
        	 return ActionResult.MINE_HIT;      // 地雷を踏んだ
        }

        floodOpen(y, x);      // 安全なマスなら、連鎖も含めて開く
        return ActionResult.SUCCESS;
    }
    
    
    // 連鎖オープン：周囲に地雷がないマスなら、周囲8マスも自動で開く
    void floodOpen(int y, int x) {
        // 1. 盤面の外なら終了
    	if (!isInside(y, x)) {
    	    return;
    	}

        Cell c = cells[y][x];

        // 2. すでに開いている・旗がある・地雷なら終了（終わる条件）
        if (c.isOpened() || c.isFlagged() || c.isMine()) {  // 読む → getter
            return;
        }

        // 3. 開く
        c.open();   // 開く → Cell にお願いする

        // 4. 周囲に地雷がないなら、周囲8マスにも同じ処理をする
        if (c.getAdjacentMines()  == 0) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    floodOpen(y + dy, x + dx);   //再帰 （自分自身を呼ぶ処理）
                    
                }
            }
        }
    }
    
    // 地雷以外のマスをすべて開いたら true
    public boolean isCleared() {
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                Cell c = cells[y][x];
                if (!c.isMine() && !c.isOpened()) { //地雷ではなく、かつ、まだ開いていないマス
                    return false;   // 開いていない安全なマスが1つでもあれば、まだクリアではない
                }
            }
        }
        return true;   // 最後まで見て、見つからなかったらクリア
    }
    
 // 旗を立てる。すでに立っていれば外す
    public ActionResult toggleFlag(int y, int x) {
    	if (!isInside(y, x)) {
    		 return ActionResult.OUT_OF_BOARD;
    	}

        Cell c = cells[y][x];

        if (c.isOpened()) {
        	 return ActionResult.CANNOT_FLAG_OPENED;
        }

        c.toggleFlag();   // 旗の切り替え → Cell にお願いする
        return ActionResult.SUCCESS;
    }

    // すべての地雷に旗があり、地雷でないマスに旗が1つもなければ true
    public boolean allMinesFlagged() {
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                Cell c = cells[y][x];
                if (c.isMine() != c.isFlagged()) {
                    return false;   // 食い違うマスが1つでもあれば、まだクリアではない
                }
            }
        }
        return true;
    }
}
    
	/* ConsoleViewに移動
	 *    public void print() {  //盤面の表示
	 	   
			for (int y = 0; y < rows; y++) {
				   for (int x = 0; x < cols; x++) {
				       Cell c = cells[y][x];
				       
				       if (c.isOpened()) {
				           if (c.isMine()) {
				               System.out.print("* ");
				           } else if (c.getAdjacentMines() == 0) {
				               System.out.print(". ");
				           } else {
				               System.out.print(c.getAdjacentMines() + " ");
				           }
				       } else if (c.isFlagged()) { //旗があるか
				           System.out.print("F "); //あるならFと表示
				       } else {
				           System.out.print("# "); //ないなら#と表示
				       }
				   }
				   System.out.println();
				}
			    
		   }
			
		
	
	   // 確認用の表示：全部のマスを見せる（今までの print と同じ）
	public void printAnswer() {
		
			for (int y = 0; y < rows; y++) {
				   for (int x = 0; x < cols; x++) {
				       Cell c = cells[y][x];
	           
	           if (c.isMine()) {
	               System.out.print("* ");
	           } else if (c.getAdjacentMines() == 0) {
	               System.out.print(". ");
	           } else {
	               System.out.print(c.getAdjacentMines() + " ");
	           }
	       }
	       System.out.println();
	   }
	}
	*/




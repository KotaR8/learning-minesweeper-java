package minesweeper;

import java.util.Random;

public class Board {
    Cell[][] cells;
    int rows;
    int cols;

    // コンストラクタ：盤面を作ってすぐ使える状態にする
    public Board(int rows, int cols, int mineCount) { //行、列、地雷数をMainで入れる
        this.rows = rows; //行
        this.cols = cols; //列
        this.cells = new Cell[rows][cols];//指定された配列の数で「空の箱」を作る。中身はまだ null

         for (int y = 0; y < rows; y++) {//行（縦）を上から順に見る
            for (int x = 0; x < cols; x++) {//列（横）を左から順に見る
                cells[y][x] = new Cell();//[0][0]からCellメソッドを読んでインスタンス化（マスを作る）
            }
    }

	/*  cells[0][2].mine = true; 地雷位置固定にするときはこれを有効化、Randomをコメントアウト
	 cells[2][4].mine = true;
	 cells[3][0].mine = true;*/
        
			Random random = new Random();//newでJavaAPIRandomを読んでるがimport 使ってるから省略できる
				//java.util.Random random = new java.util.Random(); 
			int placed = 0; // 置いた地雷の数、初期値は0
				
				
				while (placed < mineCount) { //置いた数が地雷数より少なければ
				    int y = random.nextInt(rows); //行をランダムで選ぶ
				    int x = random.nextInt(cols); //列をランダムで選ぶ
				    
				    if (!cells[y][x].mine) { //mineがまだマスにないなら
				        cells[y][x].mine = true; //地雷を置く（true）にする
				        placed++; //置いた時だけ1カウント
				    }
				}

    
    countAdjacentMines();  // 地雷を置き終わったあとに数える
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
                           continue;   // 自分自身は数えない
                       }

                       int ny = y + dy;   // 調べるマスの行
                       int nx = x + dx;   // 調べるマスの列

                       
                       if (ny >= 0 && ny < rows && nx >= 0 && nx < cols) { // 盤面の外に出ていないか確認
                           if (cells[ny][nx].mine) { //地雷があったら
                               count++; //カウント
                           }
                       }
                   }
               }

               cells[y][x].adjacentMines = count;
           }
       }
    }

   public void print() {  //盤面の表示
	   
		for (int y = 0; y < rows; y++) {
			   for (int x = 0; x < cols; x++) {
			       Cell c = cells[y][x];
			       
			       if (c.opened) {
			           if (c.mine) {
			               System.out.print("* ");
			           } else if (c.adjacentMines == 0) {
			               System.out.print(". ");
			           } else {
			               System.out.print(c.adjacentMines + " ");
			           }
			       } else if (c.flagged) { //旗があるか
			           System.out.print("F "); //あるならFと表示
			       } else {
			           System.out.print("# "); //ないなら#と表示
			       }
			   }
			   System.out.println();
			}
		    
	   }
		/* // 列番号の行
		 System.out.print("  ");   // 行番号の分の空白
		 for (int x = 0; x < cols; x++) {
		   System.out.print((x + 1) + " ");
		 }
		 System.out.println();
		
		 for (int y = 0; y < rows; y++) {
		   System.out.print((y + 1) + " ");   // 行番号
		
		   for (int x = 0; x < cols; x++) {
		       Cell c = cells[y][x];
		       if (c.opened) {
		           if (c.mine) {
		               System.out.print("* ");
		           } else if (c.adjacentMines == 0) {
		               System.out.print(". ");
		           } else {
		               System.out.print(c.adjacentMines + " ");
		           }
		       } else if (c.flagged) {
		           System.out.print("F ");
		       } else {
		           System.out.print("# ");
		       }
		   }
		   System.out.println();
		 }*/
		
	

   // 確認用の表示：全部のマスを見せる（今までの print と同じ）
    public void printAnswer() {
    	
		for (int y = 0; y < rows; y++) {
			   for (int x = 0; x < cols; x++) {
			       Cell c = cells[y][x];
               
               if (c.mine) {
                   System.out.print("* ");
               } else if (c.adjacentMines == 0) {
                   System.out.print(". ");
               } else {
                   System.out.print(c.adjacentMines + " ");
               }
           }
           System.out.println();
       }
    }
    
    // マスを開く。地雷を開いてしまったら true、それ以外は false を返す
    public boolean open(int y, int x) {
        // 1. 盤面の外ならなにもしない
        if (y < 0 || y >= rows || x < 0 || x >= cols) {
            System.out.println("盤面の外です");
            return false;
        }

        Cell c = cells[y][x];

        // 2. すでに開いているならなにもしない
        if (c.opened) {
            System.out.println("すでに開いています");
            return false;
        }
        
       // 3.旗が立っているなら何もしない
        if (c.flagged) {
            System.out.println("旗が立っています。先に旗を外してください");
            return false;
        }

        // 4. 開く
        c.opened = true;

        // 地雷なら true（負け）、そうでなければ false
        return c.mine;
    }
    
    // 地雷以外のマスをすべて開いたら true
    public boolean isCleared() {
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                Cell c = cells[y][x];
                if (!c.mine && !c.opened) { //地雷ではなく、かつ、まだ開いていないマス
                    return false;   // 開いていない安全なマスが1つでもあれば、まだクリアではない
                }
            }
        }
        return true;   // 最後まで見て、見つからなかったらクリア
    }
    
 // 旗を立てる。すでに立っていれば外す
    public void toggleFlag(int y, int x) {
        if (y < 0 || y >= rows || x < 0 || x >= cols) {
            System.out.println("盤面の外です");
            return;
        }

        Cell c = cells[y][x];

        if (c.opened) {
            System.out.println("開いているマスには旗を立てられません");
            return;
        }

        c.flagged = !c.flagged;   // true なら false に、false なら true に切り替える
    }
    
}



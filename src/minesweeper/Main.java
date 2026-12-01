/*Cell（マス）クラス

持つデータ：地雷かどうか、開かれているか、旗が立っているか、周囲の地雷数
持つ動き：開く、旗を立てる／外す

Board（盤面）クラス

持つデータ：Cellの2次元配列、縦横サイズ、地雷数
持つ動き：地雷をランダム配置、周囲の地雷数を計算、マスを開く（0なら周囲を連鎖して開く）、勝ち負けの判定

Game（ゲーム進行）クラス

入力を受け取り、Boardに指示を出す*/



package minesweeper;

import java.util.Scanner;

public class Main { //起動用のclass
	  public static void main(String[] args) {
		  
		  		 
		  Board board = new Board(3, 3, 3);  // 行3×列3、地雷3個
		  
		  
		  
		  Scanner scanner = new Scanner(System.in);   // 入力を受け取る機械を作る

	        boolean gameOver = false;

	        while (!gameOver) {
	            board.print();

	            System.out.print("操作を選択 (1:開く 2:旗): ");
	            int action = scanner.nextInt();
	            
	            // 操作の番号が正しくないときは、ここで知らせてやり直す
	            if (action != 1 && action != 2) {
	                System.out.println("1か2を入力してください");
	                continue;   // この回の残りを飛ばして、ループの最初に戻る
	            }
	            

	            System.out.print("行を入力 (1-" + board.rows + "): ");
	            int y = scanner.nextInt() -1 ;// 内部の番号（0始まり）に直す

	            System.out.print("列を入力 (1-" + board.cols + "): ");
	            int x = scanner.nextInt() -1 ;

	            if (action == 1) {
	                if (board.open(y, x)) {
	                    gameOver = true;
	                    System.out.println("地雷を踏みました。ゲームオーバー！");
	                    board.printAnswer();
	                } else if (board.isCleared()) {
	                    gameOver = true;
	                    board.print();
	                    System.out.println("すべての安全なマスを開きました。クリア！");
	                }
	                
	            } else  {
	                board.toggleFlag(y, x);
	                
	            } 
	        }

	        scanner.close();
	    }
		  /*  System.out.println("--- 答え（確認用） ---");
	        board.printAnswer();
	        
	     // 安全なマスを開く
	        boolean hit = board.open(0, 0);
	        System.out.println("地雷を踏んだ？ " + hit);
	        board.print();

	        // 例外的なケース
	        board.open(0, 0);     // もう一度開く
	        board.open(10, 10);   // 盤面の外

	        // 答えの盤面で * の位置を見て、その座標を指定する
	        boolean hit2 = board.open(0, 2);
	        System.out.println("地雷を踏んだ？ " + hit2);
	        board.print();
	    }*/

			/* System.out.println("--- プレイヤーに見える盤面 ---");
			 board.print();   // 全部 # のはず
			
			 // 試しに数マスだけ開いた状態にする
			 board.cells[0][0].opened = true;
			 board.cells[2][2].opened = true;
			
			 System.out.println("--- 2マス開けたあと ---");
			 board.print();
	  }*/
	  
}

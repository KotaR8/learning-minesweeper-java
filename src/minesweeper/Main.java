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
		  
		  		 
		  Board board = new Board(5, 5, 3);  // 行5×列5、地雷3個
		  
		  
		  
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
	            

	            System.out.print("行を入力 (1-" + board.getRows() + "): "); //getterに置換
	            int y = scanner.nextInt() -1 ;// 内部の番号（0始まり）に直す

	            System.out.print("列を入力 (1-" + board.getCols() + "): "); //getterに置換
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
	            // 勝ちの判定：開く・旗のどちらの操作のあとでも調べる
	            if (!gameOver) {
	                if (board.isCleared()) {
	                    gameOver = true;
	                    board.print();
	                    System.out.println("すべての安全なマスを開きました。クリア！");
	                } else if (board.allMinesFlagged()) {
	                    gameOver = true;
	                    board.print();
	                    System.out.println("すべての地雷に旗を立てました。クリア！");
	                    board.printAnswer();
	                }
	            }

	        }
	        scanner.close();
	    }
	  
}

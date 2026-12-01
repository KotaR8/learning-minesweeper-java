//Game が System.out や Scanner を直接使うのをやめて、
//コンソールへの入出力を専門に担当する ConsoleView クラスに任せます。



package minesweeper;

import java.util.InputMismatchException;   // 例外処理用
import java.util.Scanner;


public class ConsoleView  implements GameView {
	
    private static final String SYMBOL_MINE = "*";
    private static final String SYMBOL_ZERO = ".";
    private static final String SYMBOL_FLAG = "F";
    private static final String SYMBOL_HIDDEN = "#";
    
    private final Scanner scanner = new Scanner(System.in);
   

    // ---------- 入力 ----------

    // メッセージを表示して、整数の入力を受け取る
    @Override
    public int readInt(String prompt) {  //例外処理
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("数字で入力してください");
                System.out.println();
                scanner.next();   // 入力された文字を読み捨てる
            }
        }
    }

    @Override
    public void close() {
        scanner.close();
    }

    // ---------- 表示 ----------

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showDifficultyMenu(Difficulty[] all) {
        System.out.println("難易度を選んでください");
        for (int i = 0; i < all.length; i++) {
            Difficulty d = all[i];
            System.out.println((i + 1) + ": " + d.getLabel()
                    + "（" + d.getRows() + "×" + d.getCols()
                    + "、地雷" + d.getMines() + "個）");
        }
    }

    @Override
    public void showUnits(Unit[] units) {
        for (int i = 0; i < units.length; i++) {
            System.out.println((i + 1) + ": " + units[i].getName()
                    + "（残り" + units[i].getUsesLeft() + "回）");
        }
    }

    // プレイヤー向けの盤面（開いていないマスは隠す）
    @Override
    public void showBoard(Board board) {
        printGrid(board, false);
    }

    // 答え（すべてのマスを見せる）
    @Override
    public void showAnswer(Board board) {
        printGrid(board, true);
    }

    
    private void printGrid(Board board, boolean revealAll) {
        for (int y = 0; y < board.getRows(); y++) {
            for (int x = 0; x < board.getCols(); x++) {
                System.out.print(symbolOf(board.getCell(y, x), revealAll) + " ");
            }
            System.out.println();
        }
    }

    // 1マスの表示用の記号を返す
    private String symbolOf(Cell c, boolean revealAll) {
        if (revealAll || c.isOpened()) {
            if (c.isMine()) {
                return SYMBOL_MINE;
            }
            if (c.getAdjacentMines() == 0) {
                return SYMBOL_ZERO;
            }
            return String.valueOf(c.getAdjacentMines());
        }
        if (c.isFlagged()) {
            return SYMBOL_FLAG;
        }
        return SYMBOL_HIDDEN;
    }
    
    // 行動の結果に応じたメッセージを表示する
    @Override
    public void showActionResult(ActionResult result) {
        switch (result) {
            case MINE_HIT:
                System.out.println("地雷を踏みました。");
                break;
            case EXPLODED:
                System.out.println("旗の位置が間違っていました。重機が爆発しました。");
                break;
            case OUT_OF_BOARD:
                System.out.println("盤面の外です");
                break;
            case ALREADY_OPENED:
                System.out.println("すでに開いています");
                break;
            case FLAGGED:
                System.out.println("旗が立っています。先に旗を外してください");
                break;
            case CANNOT_FLAG_OPENED:
                System.out.println("開いているマスには旗を立てられません");
                break;
            default:
                break;   // SUCCESS は何も表示しない
        }
    }
}

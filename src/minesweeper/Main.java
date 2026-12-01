package minesweeper;

import java.util.Scanner;

public class Main {
	


    // 使用回数が残っているユニットが1つでもあれば true
    static boolean anyUnitLeft(Unit[] units) {
        for (int i = 0; i < units.length; i++) {
            if (units[i].hasUsesLeft()) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 難易度を選ぶ
        Difficulty[] all = Difficulty.values();
        int choice = 0;
        while (choice < 1 || choice > all.length) {
            System.out.println("難易度を選んでください");
            for (int i = 0; i < all.length; i++) {
                Difficulty d = all[i];
                System.out.println((i + 1) + ": " + d.getLabel()
                        + "（" + d.getRows() + "×" + d.getCols()
                        + "、地雷" + d.getMines() + "個）");
            }
            choice = scanner.nextInt();
        }

        Difficulty selected = all[choice - 1];
        Board board = new Board(selected.getRows(), selected.getCols(), selected.getMines());

        Unit[] units = { new Worker(), new HeavyMachine(), new Drone() };
        
        board.openStartArea();   // スタート地点を開ける

        boolean gameOver = false;
        int turns = 0;

        while (!gameOver) {
            board.print();
            System.out.println(); //改行

            // 使えるユニットの一覧
            for (int i = 0; i < units.length; i++) {
                System.out.println((i + 1) + ": " + units[i].getName()
                        + "（残り" + units[i].getUsesLeft() + "回）");
            }

            System.out.print("ユニットを選択: ");
            int u = scanner.nextInt();
            if (u < 1 || u > units.length) {
                System.out.println("番号が違います");
                System.out.println();
                continue;
            }

            Unit unit = units[u - 1];
            if (!unit.hasUsesLeft()) {
                System.out.println(unit.getName() + "はもう使えません");
                System.out.println();
                continue;
            }

            System.out.print("操作を選択 (1:行動 2:旗): ");
            int action = scanner.nextInt();
            if (action != 1 && action != 2) {
                System.out.println("1か2を入力してください");
                System.out.println();
                continue;
            }
            // ↓ 追加：旗を立てられないユニットは、行・列を聞く前にここで止める
            if (action == 2 && !unit.canFlag()) {
                System.out.println(unit.getName() + "は旗を立てられません");
                System.out.println();
                continue;
            }
            System.out.print("行を入力 (1-" + board.getRows() + "): ");
            int y = scanner.nextInt() - 1;

            System.out.print("列を入力 (1-" + board.getCols() + "): ");
            int x = scanner.nextInt() - 1;
            
            // ↓ 追加：そのユニットで選べるマスか
            if (!unit.canSelect(board, y, x)) {
                System.out.println(unit.getName() + "では、そのマスは選べません");
                continue;
            }


            boolean hit;
            if (action == 1) {
                hit = unit.act(board, y, x);
            } else {
                hit = unit.flag(board, y, x);
            }
            turns++;

            if (hit) {
                gameOver = true;
                System.out.println("地雷を踏みました。ゲームオーバー！");
                board.printAnswer();
            } else if (board.isCleared()) {
                gameOver = true;
                board.print();
                System.out.println("すべての安全なマスを開きました。クリア！（" + turns + "ターン）");
            } else if (board.allMinesFlagged()) {
                gameOver = true;
                board.print();
                System.out.println("すべての地雷に旗を立てました。クリア！（" + turns + "ターン）");
            } else if (!anyUnitLeft(units)) {
                gameOver = true;
                System.out.println("使えるユニットがなくなりました。ゲームオーバー！");
                board.printAnswer();
            }
        }

        scanner.close();
    }
}
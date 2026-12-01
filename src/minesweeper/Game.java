package minesweeper;

public class Game {
	private final GameView view;   // 具体的なクラスではなく、インタフェースの型
    private Board board;
    private Unit[] units;
    private GameState state;
    private int turns;
    
    public Game(GameView view) {// どの表示を使うかは、外から受け取る
		this.view = view;
	}

    // ゲームを最初から最後まで進める
    public void start() {
        Difficulty difficulty = chooseDifficulty();
        board = new Board(difficulty.getRows(), difficulty.getCols(), difficulty.getMines());
        board.openStartArea();

        units = new Unit[] { new Worker(), new HeavyMachine(), new Drone() };
        state = GameState.PLAYING;
        turns = 0;

        while (state == GameState.PLAYING) {
            playTurn();
        }

        showResult();
        view.close();
    }

    // 難易度を選んで返す
    private Difficulty chooseDifficulty() {
        Difficulty[] all = Difficulty.values();
        int choice = 0;
        while (choice < 1 || choice > all.length) {
        	view.showDifficultyMenu(all);
            choice = view.readInt("番号を入力: ");
            System.out.println();
        }
        return all[choice - 1];
    }

    // 盤面とユニットの一覧を表示する
    private void showStatus() {
    	 view.showBoard(board);
         view.showMessage("");
         view.showUnits(units);
        
    }

    // 1ターン分の処理
    private void playTurn() {
        showStatus();

        int u = view.readInt("ユニットを選択: ");
        if (u < 1 || u > units.length) {
            System.out.println("番号が違います");
            return;   // このターンの処理を終えて、ループの最初に戻る
        }

        Unit unit = units[u - 1];
        if (!unit.hasUsesLeft()) {
        	 view.showMessage(unit.getName() + "はもう使えません");
            return;
        }

        int action = view.readInt("操作を選択 (1:行動 2:旗): ");
        if (action != 1 && action != 2) {
        	view.showMessage("1か2を入力してください");
            return;
        }

        if (action == 2 && !(unit instanceof Flagger)) {
        	view.showMessage(unit.getName() + "は旗を立てられません");
            return;
        }

        
        int y = view.readInt("行を入力 (1-" + board.getRows() + "): ") - 1;
        int x = view.readInt("列を入力 (1-" + board.getCols() + "): ") - 1;
        
        
        if (!unit.canSelect(board, y, x)) {
        	view.showMessage(unit.getName() + "では、そのマスは選べません");
            return;
        }

        ActionResult result;
        if (action == 1) {
            result = unit.act(board, y, x);
        } else {
            Flagger flagger = (Flagger) unit;
            result = flagger.flag(board, y, x);
        }

        view.showActionResult(result);

        if (!result.isAccepted()) {
            return;   // 受け付けられなかったので、ターンは消費しない
        }
        turns++;

        judge(result);
    }

    // 行動のあとの勝ち負けを判定して、状態を更新する
    private void judge(ActionResult result) {
        if (result.isFatal()) {
            state = GameState.LOST;
            view.showAnswer(board);
        } else if (board.isCleared()) {
            state = GameState.CLEARED;
            view.showBoard(board);
            view.showMessage("すべての安全なマスを開きました。");
        } else if (board.allMinesFlagged()) {
            state = GameState.CLEARED;
            view.showBoard(board);
            view.showMessage("すべての地雷に旗を立てました。");
        } else if (!anyUnitLeft()) {
            state = GameState.LOST;
            view.showMessage("使えるユニットがなくなりました。");
            view.showAnswer(board);
        }
    }
    // 使用回数が残っているユニットが1つでもあれば true
    private boolean anyUnitLeft() {
        for (int i = 0; i < units.length; i++) {
            if (units[i].hasUsesLeft()) {
                return true;
            }
        }
        return false;
    }

    // ゲーム終了後の結果の表示
    private void showResult() {
    	 switch (state) {
         case CLEARED -> {
        	 view.showMessage("クリア！（" + turns + "ターン）");
         }
         case LOST -> {
        	 view.showMessage("ゲームオーバー！");
         }
         default -> {
             break;
         }
    	}
    }
}

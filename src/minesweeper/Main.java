package minesweeper;

public class Main {
    public static void main(String[] args) {
    	GameView view = new ConsoleView();
        Game game = new Game(view);
        game.start();
    }
}
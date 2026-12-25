//запуск программы: выбор расстановки и старт игры.
public class Main {
    public static void main(String[] args) {
        ConsoleInput consoleInput = new ConsoleInput();

        BoardLayout chosenBoardLayout = consoleInput.askUserToChooseBoardLayout();

        Board board = new Board(chosenBoardLayout);
        ChessGame chessGame = new ChessGame(board, consoleInput);
        chessGame.startGame();
    }
}

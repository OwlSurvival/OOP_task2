import java.util.ArrayList;

//игра: показывает доску, спрашивает ходы и проверяет, не закончилась ли партия.
public class ChessGame {
    private Board board;
    private ConsoleInput consoleInput;
    private BoardPrinter boardPrinter;
    private ArrayList<GameStateChecker> allGameStateCheckers;

    public ChessGame(Board board, ConsoleInput consoleInput) {
        this.board = board;
        this.consoleInput = consoleInput;
        this.boardPrinter = new BoardPrinter();

        this.allGameStateCheckers = new ArrayList<>();
        this.allGameStateCheckers.add(new CheckmateChecker());
        this.allGameStateCheckers.add(new StalemateChecker());
    }

    public void startGame() {
        Side sideWhoMoves = Side.WHITE;
        GameStatus currentGameStatus = checkCurrentGameStatus(sideWhoMoves);

        while (currentGameStatus == GameStatus.IN_PROGRESS) {
            boardPrinter.printBoard(board);

            if (sideWhoMoves == Side.WHITE) {
                System.out.println("Ход белых.");
            } else {
                System.out.println("Ход чёрных.");
            }

            Move moveMadeByUser = consoleInput.askUserForMove(board, sideWhoMoves, boardPrinter);
            board.makeMoveOnBoard(moveMadeByUser);

            sideWhoMoves = sideWhoMoves.getOppositeSide();
            currentGameStatus = checkCurrentGameStatus(sideWhoMoves);
        }

        boardPrinter.printBoard(board);
        System.out.println("Игра окончена: " + currentGameStatus.getMessageForUser() + ".");
    }

    private GameStatus checkCurrentGameStatus(Side sideWhoMustMove) {
        for (int i = 0; i < allGameStateCheckers.size(); i++) {
            GameStateChecker currentChecker = allGameStateCheckers.get(i);
            GameStatus statusAfterCheck = currentChecker.checkGameState(board, sideWhoMustMove);

            if (statusAfterCheck != GameStatus.IN_PROGRESS) {
                return statusAfterCheck;
            }
        }

        return GameStatus.IN_PROGRESS;
    }
}

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

//тесты: проверяют, что известные шахматные партии разыгрываются без ошибок.
public class ChessGamesTest {

    @Test
    public void foolsMateIsPlayedWithoutErrors() {
        String[] movesOfGame = {"f2-f3", "e7-e5", "g2-g4", "d8-h4"};
        GameStatus result = playGameAndGetResult(movesOfGame);
        assertEquals(GameStatus.WHITE_KING_IS_CHECKMATED, result);
    }

    @Test
    public void scholarsMateIsPlayedWithoutErrors() {
        String[] movesOfGame = {"e2-e4", "e7-e5", "f1-c4", "b8-c6", "d1-h5", "g8-f6", "h5-f7"};
        GameStatus result = playGameAndGetResult(movesOfGame);
        assertEquals(GameStatus.BLACK_KING_IS_CHECKMATED, result);
    }

    @Test
    public void carlsenKramnikGameIsPlayedWithoutErrors() {
        String[] movesOfGame = {
                "d2-d4", "d7-d5", "c2-c4", "e7-e6", "b1-c3", "g8-f6", "c4-d5", "e6-d5",
                "c1-g5", "c7-c6", "e2-e3", "c8-f5", "d1-f3", "f5-g6", "g5-f6", "d8-f6",
                "f3-f6", "g7-f6", "g1-f3", "b8-d7", "f3-h4", "f8-e7", "c3-e2", "d7-b6",
                "e2-g3", "e7-b4", "e1-d1", "b6-a4", "g3-f5", "e8-d7", "a1-b1", "d7-e6",
                "f1-d3", "h8-c8", "d1-e2", "b4-f8", "g2-g4", "c6-c5", "h4-g2", "c5-d4",
                "e3-d4", "f8-d6", "h2-h4", "h7-h5", "f5-g7", "e6-e7", "g4-h5", "g6-d3",
                "e2-d3", "e7-d7", "g2-e3", "a4-b6", "e3-g4", "c8-h8", "h1-e1", "d6-e7",
                "g7-f5", "e7-d8", "h5-h6", "a8-c8", "b2-b3", "c8-c6", "g4-e3", "d8-c7",
                "b1-c1", "c6-c1", "e1-c1", "c7-f4", "c1-c5", "d7-e6", "f5-g7", "e6-d6",
                "e3-g4", "b6-d7", "c5-c2", "f6-f5", "g7-f5", "d6-e6", "f5-g7", "e6-d6",
                "c2-e2", "d6-c6", "e2-e8", "h8-e8", "g7-e8", "d7-f8", "g4-e5", "f4-e5",
                "d4-e5", "c6-d7", "e8-f6", "d7-e6", "h4-h5", "e6-e5", "f6-d7", "f8-d7",
                "h6-h7", "d7-c5", "d3-e2"
        };
        GameStatus result = playGameAndGetResult(movesOfGame);
        assertEquals(GameStatus.IN_PROGRESS, result);
    }

    private GameStatus playGameAndGetResult(String[] movesOfGame) {
        Board board = new Board(new ClassicBoardLayout());
        Side sideWhoMoves = Side.WHITE;

        for (int i = 0; i < movesOfGame.length; i++) {
            assertEquals(GameStatus.IN_PROGRESS, checkGameStatus(board, sideWhoMoves));

            Move currentMove = createMoveFromText(movesOfGame[i]);
            Piece movingPiece = board.getPieceOnCell(currentMove.fromCell);
            assertNotNull(movingPiece);
            assertTrue(movingPiece.getPossibleCellsToMoveTo(board).contains(currentMove.toCell));
            assertTrue(board.willKingBeSafeAfterThisMove(sideWhoMoves, currentMove));

            board.makeMoveOnBoard(currentMove);
            sideWhoMoves = sideWhoMoves.getOppositeSide();
        }

        return checkGameStatus(board, sideWhoMoves);
    }

    private GameStatus checkGameStatus(Board board, Side sideWhoMoves) {
        CheckmateChecker checkmateChecker = new CheckmateChecker();
        GameStatus statusAfterCheckmateCheck = checkmateChecker.checkGameState(board, sideWhoMoves);
        if (statusAfterCheckmateCheck != GameStatus.IN_PROGRESS) {
            return statusAfterCheckmateCheck;
        }

        StalemateChecker stalemateChecker = new StalemateChecker();
        return stalemateChecker.checkGameState(board, sideWhoMoves);
    }

    private Move createMoveFromText(String moveText) {
        String[] cellTexts = moveText.split("-");
        Cell fromCell = createCellFromText(cellTexts[0]);
        Cell toCell = createCellFromText(cellTexts[1]);
        return new Move(fromCell, toCell);
    }

    private Cell createCellFromText(String cellText) {
        char columnLetter = cellText.charAt(0);
        int row = Character.getNumericValue(cellText.charAt(1));
        Column column = Column.getColumnByLetter(columnLetter);
        return new Cell(column, row);
    }
}

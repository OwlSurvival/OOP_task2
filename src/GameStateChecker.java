import java.util.ArrayList;
import java.util.Set;

// мат или пат.
public abstract class GameStateChecker {
    public abstract GameStatus checkGameState(Board board, Side sideWhoMustMove);

    protected boolean hasAtLeastOneSafeMove(Board board, Side sideWhoMustMove) {
        ArrayList<Piece> allPiecesOfSide = board.getAllPiecesOfSide(sideWhoMustMove);

        for (int i = 0; i < allPiecesOfSide.size(); i++) {
            Piece currentPiece = allPiecesOfSide.get(i);
            Set<Cell> possibleCells = currentPiece.getPossibleCellsToMoveTo(board);

            for (Cell targetCell : possibleCells) {
                Move possibleMove = new Move(currentPiece.getCurrentCell(), targetCell);
                if (board.willKingBeSafeAfterThisMove(sideWhoMustMove, possibleMove)) {
                    return true;
                }
            }
        }

        return false;
    }
}

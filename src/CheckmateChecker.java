//проверяет, поставлен ли мат стороне, которая должна ходить.
public class CheckmateChecker extends GameStateChecker {
    @Override
    public GameStatus checkGameState(Board board, Side sideWhoMustMove) {
        Piece kingOfSide = board.findKingOfSide(sideWhoMustMove);
        if (kingOfSide == null) {
            return GameStatus.IN_PROGRESS;
        }

        Side oppositeSide = sideWhoMustMove.getOppositeSide();
        Cell kingCell = kingOfSide.getCurrentCell();

        if (!board.isCellAttackedBySide(kingCell, oppositeSide)) {
            return GameStatus.IN_PROGRESS;
        }

        if (hasAtLeastOneSafeMove(board, sideWhoMustMove)) {
            return GameStatus.IN_PROGRESS;
        }

        if (sideWhoMustMove == Side.WHITE) {
            return GameStatus.WHITE_KING_IS_CHECKMATED;
        }
        return GameStatus.BLACK_KING_IS_CHECKMATED;
    }
}

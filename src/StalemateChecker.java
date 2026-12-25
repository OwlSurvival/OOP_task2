//пат
public class StalemateChecker extends GameStateChecker {
    @Override
    public GameStatus checkGameState(Board board, Side sideWhoMustMove) {
        Piece kingOfSide = board.findKingOfSide(sideWhoMustMove);

        if (kingOfSide != null) {
            Cell kingCell = kingOfSide.getCurrentCell();
            Side oppositeSide = sideWhoMustMove.getOppositeSide();
            if (board.isCellAttackedBySide(kingCell, oppositeSide)) {
                return GameStatus.IN_PROGRESS;
            }
        }

        if (hasAtLeastOneSafeMove(board, sideWhoMustMove)) {
            return GameStatus.IN_PROGRESS;
        }

        return GameStatus.STALEMATE;
    }
}

import java.util.HashSet;
import java.util.Set;


public class King extends Piece {
    public King(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    public String getSymbolForBoardPrinting() {
        return "♚";
    }

    @Override
    protected Set<Shift> getMoveShifts() {
        Set<Shift> moveShifts = new HashSet<>();

        for (int columnShift = -1; columnShift <= 1; columnShift++) {
            for (int rowShift = -1; rowShift <= 1; rowShift++) {
                if (columnShift == 0 && rowShift == 0) {
                    continue;
                }
                moveShifts.add(new Shift(columnShift, rowShift));
            }
        }

        return moveShifts;
    }

    @Override
    protected boolean canPieceMoveToCell(Cell targetCell, Board board) {
        if (!super.canPieceMoveToCell(targetCell, board)) {
            return false;
        }

        Side oppositeSide = getPieceSide().getOppositeSide();
        return !board.isCellAttackedBySide(targetCell, oppositeSide);
    }
}

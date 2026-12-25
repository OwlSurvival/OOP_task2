import java.util.HashSet;
import java.util.Set;


public abstract class Piece {
    private Side pieceSide;
    private Cell currentCell;

    protected Piece(Side pieceSide, Cell currentCell) {
        this.pieceSide = pieceSide;
        this.currentCell = currentCell;
    }

    public Side getPieceSide() {
        return pieceSide;
    }

    public Cell getCurrentCell() {
        return currentCell;
    }

    public void setCurrentCell(Cell currentCell) {
        this.currentCell = currentCell;
    }

    public abstract String getSymbolForBoardPrinting();

    public Set<Cell> getPossibleCellsToMoveTo(Board board) {
        Set<Cell> possibleCells = new HashSet<>();
        Set<Shift> moveShifts = getMoveShifts();

        for (Shift currentShift : moveShifts) {
            if (currentCell.canMoveByShift(currentShift)) {
                Cell targetCell = currentCell.getCellAfterShift(currentShift);
                if (canPieceMoveToCell(targetCell, board)) {
                    possibleCells.add(targetCell);
                }
            }
        }
        return possibleCells;
    }

    public Set<Cell> getCellsAttackedByPiece(Board board) {
        Set<Cell> attackedCells = new HashSet<>();
        Set<Shift> attackShifts = getAttackShifts();

        for (Shift currentShift : attackShifts) {
            if (currentCell.canMoveByShift(currentShift)) {
                Cell targetCell = currentCell.getCellAfterShift(currentShift);
                if (canPieceAttackCell(targetCell, board)) {
                    attackedCells.add(targetCell);
                }
            }
        }
        return attackedCells;
    }

    protected abstract Set<Shift> getMoveShifts();

    protected Set<Shift> getAttackShifts() {
        return getMoveShifts();
    }

    protected boolean canPieceMoveToCell(Cell targetCell, Board board) {
        if (board.isCellEmpty(targetCell)) {
            return true;
        }
        Piece pieceOnTargetCell = board.getPieceOnCell(targetCell);
        return pieceOnTargetCell.getPieceSide() != pieceSide;
    }

    protected boolean canPieceAttackCell(Cell targetCell, Board board) {
        return true;
    }
}

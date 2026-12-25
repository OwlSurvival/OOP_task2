
public abstract class SlidingPiece extends Piece {
    protected SlidingPiece(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    protected boolean canPieceMoveToCell(Cell targetCell, Board board) {
        if (!super.canPieceMoveToCell(targetCell, board)) {
            return false;
        }
        return canPieceAttackCell(targetCell, board);
    }

    @Override
    protected boolean canPieceAttackCell(Cell targetCell, Board board) {
        return areAllCellsBetweenEmpty(targetCell, board);
    }

    private boolean areAllCellsBetweenEmpty(Cell targetCell, Board board) {
        Cell currentCell = getCurrentCell();

        int columnStep = 0;
        if (targetCell.column.ordinal() > currentCell.column.ordinal()) {
            columnStep = 1;
        }
        if (targetCell.column.ordinal() < currentCell.column.ordinal()) {
            columnStep = -1;
        }

        int rowStep = 0;
        if (targetCell.row > currentCell.row) {
            rowStep = 1;
        }
        if (targetCell.row < currentCell.row) {
            rowStep = -1;
        }

        Shift stepShift = new Shift(columnStep, rowStep);
        Cell cellToCheck = currentCell.getCellAfterShift(stepShift);

        while (!cellToCheck.equals(targetCell)) {
            if (!board.isCellEmpty(cellToCheck)) {
                return false;
            }
            cellToCheck = cellToCheck.getCellAfterShift(stepShift);
        }

        return true;
    }
}

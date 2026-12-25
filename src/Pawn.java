import java.util.HashSet;
import java.util.Set;


public class Pawn extends Piece {
    public Pawn(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    public String getSymbolForBoardPrinting() {
        return "♟";
    }

    @Override
    protected Set<Shift> getMoveShifts() {
        int forwardDirection = getForwardDirection();
        Set<Shift> moveShifts = new HashSet<>();

        moveShifts.add(new Shift(0, forwardDirection));
        moveShifts.add(new Shift(-1, forwardDirection));
        moveShifts.add(new Shift(1, forwardDirection));

        if (getCurrentCell().row == getStartRow()) {
            moveShifts.add(new Shift(0, forwardDirection * 2));
        }

        return moveShifts;
    }

    @Override
    protected Set<Shift> getAttackShifts() {
        int forwardDirection = getForwardDirection();
        Set<Shift> attackShifts = new HashSet<>();

        attackShifts.add(new Shift(-1, forwardDirection));
        attackShifts.add(new Shift(1, forwardDirection));

        return attackShifts;
    }

    @Override
    protected boolean canPieceMoveToCell(Cell targetCell, Board board) {
        Cell currentCell = getCurrentCell();

        if (targetCell.column == currentCell.column) {
            if (!board.isCellEmpty(targetCell)) {
                return false;
            }

            int rowDifference = Math.abs(targetCell.row - currentCell.row);
            if (rowDifference == 2) {
                int middleRow = (targetCell.row + currentCell.row) / 2;
                Cell middleCell = new Cell(currentCell.column, middleRow);
                return board.isCellEmpty(middleCell);
            }

            return true;
        }

        if (board.isCellEmpty(targetCell)) {
            return false;
        }
        Piece pieceOnTargetCell = board.getPieceOnCell(targetCell);
        return pieceOnTargetCell.getPieceSide() != getPieceSide();
    }

    private int getForwardDirection() {
        if (getPieceSide() == Side.WHITE) {
            return 1;
        }
        return -1;
    }

    private int getStartRow() {
        if (getPieceSide() == Side.WHITE) {
            return 2;
        }
        return 7;
    }
}

import java.util.HashSet;
import java.util.Set;


public class Bishop extends SlidingPiece {
    public Bishop(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    public String getSymbolForBoardPrinting() {
        return "♝";
    }

    @Override
    protected Set<Shift> getMoveShifts() {
        Set<Shift> moveShifts = new HashSet<>();

        for (int shiftSize = -7; shiftSize <= 7; shiftSize++) {
            if (shiftSize == 0) {
                continue;
            }
            moveShifts.add(new Shift(shiftSize, shiftSize));
            moveShifts.add(new Shift(shiftSize, -shiftSize));
        }

        return moveShifts;
    }
}

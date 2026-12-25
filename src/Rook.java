import java.util.HashSet;
import java.util.Set;


public class Rook extends SlidingPiece {
    public Rook(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    public String getSymbolForBoardPrinting() {
        return "♜";
    }

    @Override
    protected Set<Shift> getMoveShifts() {
        Set<Shift> moveShifts = new HashSet<>();

        for (int shiftSize = -7; shiftSize <= 7; shiftSize++) {
            if (shiftSize == 0) {
                continue;
            }
            moveShifts.add(new Shift(shiftSize, 0));
            moveShifts.add(new Shift(0, shiftSize));
        }

        return moveShifts;
    }
}

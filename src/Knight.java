import java.util.HashSet;
import java.util.Set;


public class Knight extends Piece {
    public Knight(Side pieceSide, Cell currentCell) {
        super(pieceSide, currentCell);
    }

    @Override
    public String getSymbolForBoardPrinting() {
        return "♞";
    }

    @Override
    protected Set<Shift> getMoveShifts() {
        Set<Shift> moveShifts = new HashSet<>();

        moveShifts.add(new Shift(1, 2));
        moveShifts.add(new Shift(2, 1));
        moveShifts.add(new Shift(2, -1));
        moveShifts.add(new Shift(1, -2));
        moveShifts.add(new Shift(-1, -2));
        moveShifts.add(new Shift(-2, -1));
        moveShifts.add(new Shift(-2, 1));
        moveShifts.add(new Shift(-1, 2));

        return moveShifts;
    }
}

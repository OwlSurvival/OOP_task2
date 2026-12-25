//ход фигуры: из какой клетки в какую.
public class Move {
    public final Cell fromCell;
    public final Cell toCell;

    public Move(Cell fromCell, Cell toCell) {
        this.fromCell = fromCell;
        this.toCell = toCell;
    }

    @Override
    public String toString() {
        return fromCell + "-" + toCell;
    }
}

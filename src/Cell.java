
public class Cell {
    public final Column column;
    public final int row;

    public Cell(Column column, int row) {
        this.column = column;
        this.row = row;
    }

    public boolean canMoveByShift(Shift shift) {
        int newColumnIndex = column.ordinal() + shift.columnShift;
        int newRow = row + shift.rowShift;

        if (newColumnIndex < 0 || newColumnIndex > 7) {
            return false;
        }
        if (newRow < 1 || newRow > 8) {
            return false;
        }
        return true;
    }

    public Cell getCellAfterShift(Shift shift) {
        int newColumnIndex = column.ordinal() + shift.columnShift;
        int newRow = row + shift.rowShift;
        Column newColumn = Column.values()[newColumnIndex];

        return new Cell(newColumn, newRow);
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        Cell otherCell = (Cell) otherObject;
        if (column != otherCell.column) {
            return false;
        }
        return row == otherCell.row;
    }

    @Override
    public int hashCode() {
        int result = column.hashCode();
        result = 31 * result + row;
        return result;
    }

    @Override
    public String toString() {
        return column.name().toLowerCase() + row;
    }
}

import java.util.HashSet;
import java.util.Set;


public class BoardPrinter {
    private static final String RESET_COLOR_CODE = "\u001B[0m";
    private static final String WHITE_PIECE_TEXT_COLOR = "\u001B[97m";
    private static final String BLACK_PIECE_TEXT_COLOR = "\u001B[30m";
    private static final String LIGHT_SQUARE_BACKGROUND = "\u001B[47m";
    private static final String DARK_SQUARE_BACKGROUND = "\u001B[0;100m";
    private static final String HIGHLIGHTED_SQUARE_BACKGROUND = "\u001B[45m";
    private static final String HIDDEN_SYMBOL_COLOR_ON_LIGHT_SQUARE = "\u001B[37m";
    private static final String HIDDEN_SYMBOL_COLOR_ON_DARK_SQUARE = "\u001B[90m";
    private static final String HIDDEN_SYMBOL_COLOR_ON_HIGHLIGHTED_SQUARE = "\u001B[35m";
    private static final String EMPTY_CELL_SYMBOL = "♟";

    public void printBoard(Board board) {
        printBoardAndHighlightPossibleMoves(board, null);
    }

    public void printBoardAndHighlightPossibleMoves(Board board, Piece selectedPiece) {
        Set<Cell> highlightedCells = new HashSet<>();

        if (selectedPiece != null) {
            highlightedCells = selectedPiece.getPossibleCellsToMoveTo(board);
        }

        for (int row = 8; row >= 1; row--) {
            String boardLine = "";

            for (int columnIndex = 0; columnIndex < Column.values().length; columnIndex++) {
                Column currentColumn = Column.values()[columnIndex];
                Cell currentCell = new Cell(currentColumn, row);
                boolean shouldHighlightCell = highlightedCells.contains(currentCell);

                if (board.isCellEmpty(currentCell)) {
                    boardLine += getEmptyCellString(currentCell, shouldHighlightCell);
                } else {
                    Piece pieceOnCell = board.getPieceOnCell(currentCell);
                    boardLine += getPieceCellString(pieceOnCell, shouldHighlightCell);
                }
            }

            boardLine += RESET_COLOR_CODE;
            System.out.println(boardLine);
        }
    }

    private String getEmptyCellString(Cell cell, boolean shouldHighlightCell) {
        String cellBackground = getBackgroundColorForCell(cell, shouldHighlightCell);
        String hiddenSymbolColor = getHiddenSymbolColorForCell(cell, shouldHighlightCell);
        return cellBackground + hiddenSymbolColor + " " + EMPTY_CELL_SYMBOL + " ";
    }

    private String getHiddenSymbolColorForCell(Cell cell, boolean shouldHighlightCell) {
        if (shouldHighlightCell) {
            return HIDDEN_SYMBOL_COLOR_ON_HIGHLIGHTED_SQUARE;
        }
        if (Board.isCellDark(cell)) {
            return HIDDEN_SYMBOL_COLOR_ON_DARK_SQUARE;
        }
        return HIDDEN_SYMBOL_COLOR_ON_LIGHT_SQUARE;
    }

    private String getPieceCellString(Piece piece, boolean shouldHighlightCell) {
        Cell pieceCell = piece.getCurrentCell();
        String cellBackground = getBackgroundColorForCell(pieceCell, shouldHighlightCell);

        String pieceTextColor;
        if (piece.getPieceSide() == Side.WHITE) {
            pieceTextColor = WHITE_PIECE_TEXT_COLOR;
        } else {
            pieceTextColor = BLACK_PIECE_TEXT_COLOR;
        }

        return cellBackground + pieceTextColor + " " + piece.getSymbolForBoardPrinting() + " ";
    }

    private String getBackgroundColorForCell(Cell cell, boolean shouldHighlightCell) {
        if (shouldHighlightCell) {
            return HIGHLIGHTED_SQUARE_BACKGROUND;
        }
        if (Board.isCellDark(cell)) {
            return DARK_SQUARE_BACKGROUND;
        }
        return LIGHT_SQUARE_BACKGROUND;
    }
}

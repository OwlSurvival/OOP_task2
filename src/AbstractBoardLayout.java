//общая расстановка
public abstract class AbstractBoardLayout implements BoardLayout {
    protected abstract String getBackRankLetters();

    @Override
    public void placePiecesOnBoard(Board board) {
        String backRankLetters = getBackRankLetters();
        Column[] allColumns = Column.values();

        for (int columnIndex = 0; columnIndex < allColumns.length; columnIndex++) {
            Column currentColumn = allColumns[columnIndex];
            char pieceLetter = backRankLetters.charAt(columnIndex);

            Cell whitePieceCell = new Cell(currentColumn, 1);
            Piece whitePiece = createPieceByLetter(pieceLetter, Side.WHITE, whitePieceCell);
            board.putPieceOnCell(whitePieceCell, whitePiece);

            Cell blackPieceCell = new Cell(currentColumn, 8);
            Piece blackPiece = createPieceByLetter(pieceLetter, Side.BLACK, blackPieceCell);
            board.putPieceOnCell(blackPieceCell, blackPiece);
        }

        for (int columnIndex = 0; columnIndex < allColumns.length; columnIndex++) {
            Column currentColumn = allColumns[columnIndex];

            Cell whitePawnCell = new Cell(currentColumn, 2);
            board.putPieceOnCell(whitePawnCell, new Pawn(Side.WHITE, whitePawnCell));

            Cell blackPawnCell = new Cell(currentColumn, 7);
            board.putPieceOnCell(blackPawnCell, new Pawn(Side.BLACK, blackPawnCell));
        }
    }

    private Piece createPieceByLetter(char pieceLetter, Side pieceSide, Cell pieceCell) {
        if (pieceLetter == 'R') {
            return new Rook(pieceSide, pieceCell);
        }
        if (pieceLetter == 'N') {
            return new Knight(pieceSide, pieceCell);
        }
        if (pieceLetter == 'B') {
            return new Bishop(pieceSide, pieceCell);
        }
        if (pieceLetter == 'Q') {
            return new Queen(pieceSide, pieceCell);
        }
        if (pieceLetter == 'K') {
            return new King(pieceSide, pieceCell);
        }
        throw new IllegalArgumentException("Неизвестная фигура: " + pieceLetter);
    }
}

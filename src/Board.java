import java.util.HashMap;
import java.util.ArrayList;
import java.util.Set;


public class Board {
    private BoardLayout boardLayout;
    private HashMap<Cell, Piece> piecesOnBoard;
    private ArrayList<Move> allMovesThatWereMade;

    public Board(BoardLayout boardLayout) {
        this.boardLayout = boardLayout;
        this.piecesOnBoard = new HashMap<>();
        this.allMovesThatWereMade = new ArrayList<>();
        boardLayout.placePiecesOnBoard(this);
    }

    public void putPieceOnCell(Cell cell, Piece piece) {
        piece.setCurrentCell(cell);
        piecesOnBoard.put(cell, piece);
    }

    public boolean isCellEmpty(Cell cell) {
        return !piecesOnBoard.containsKey(cell);
    }

    public Piece getPieceOnCell(Cell cell) {
        return piecesOnBoard.get(cell);
    }

    public void makeMoveOnBoard(Move move) {
        Piece movingPiece = getPieceOnCell(move.fromCell);
        piecesOnBoard.remove(move.fromCell);
        putPieceOnCell(move.toCell, movingPiece);
        allMovesThatWereMade.add(move);
    }

    public ArrayList<Piece> getAllPiecesOfSide(Side side) {
        ArrayList<Piece> resultPieces = new ArrayList<>();
        for (Piece piece : piecesOnBoard.values()) {
            if (piece.getPieceSide() == side) {
                resultPieces.add(piece);
            }
        }
        return resultPieces;
    }

    public Piece findKingOfSide(Side side) {
        ArrayList<Piece> allPiecesOfSide = getAllPiecesOfSide(side);
        for (int i = 0; i < allPiecesOfSide.size(); i++) {
            Piece currentPiece = allPiecesOfSide.get(i);
            if (currentPiece instanceof King) {
                return currentPiece;
            }
        }
        return null;
    }

    public boolean isCellAttackedBySide(Cell cell, Side side) {
        ArrayList<Piece> attackingPieces = getAllPiecesOfSide(side);
        for (int i = 0; i < attackingPieces.size(); i++) {
            Piece attackingPiece = attackingPieces.get(i);
            Set<Cell> cellsAttackedByPiece = attackingPiece.getCellsAttackedByPiece(this);
            if (cellsAttackedByPiece.contains(cell)) {
                return true;
            }
        }
        return false;
    }

    public boolean willKingBeSafeAfterThisMove(Side side, Move move) {
        Board copyOfBoard = createCopyOfBoard();
        copyOfBoard.makeMoveOnBoard(move);

        Piece kingOfSide = copyOfBoard.findKingOfSide(side);
        if (kingOfSide == null) {
            return true;
        }

        Cell kingCell = kingOfSide.getCurrentCell();
        Side oppositeSide = side.getOppositeSide();
        return !copyOfBoard.isCellAttackedBySide(kingCell, oppositeSide);
    }

    public static boolean isCellDark(Cell cell) {
        int columnNumber = cell.column.ordinal() + 1;
        int sum = columnNumber + cell.row;
        return sum % 2 == 0;
    }

    private Board createCopyOfBoard() {
        Board copyOfBoard = new Board(boardLayout);
        for (int i = 0; i < allMovesThatWereMade.size(); i++) {
            copyOfBoard.makeMoveOnBoard(allMovesThatWereMade.get(i));
        }
        return copyOfBoard;
    }
}

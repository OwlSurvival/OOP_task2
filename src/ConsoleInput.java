import java.util.Scanner;
import java.util.Set;

//спрашивает у пользователя расстановку, клетку с фигурой и клетку для хода.
public class ConsoleInput {
    private Scanner scannerForReadingUserInput = new Scanner(System.in);

    public BoardLayout askUserToChooseBoardLayout() {
        System.out.println("Выберите расстановку фигур:");
        System.out.println("1 — классические шахматы");
        System.out.println("2 — шахматы Фишера (случайная расстановка)");

        while (true) {
            String userAnswer = scannerForReadingUserInput.nextLine().trim();
            if (userAnswer.equals("1")) {
                return new ClassicBoardLayout();
            }
            if (userAnswer.equals("2")) {
                FischerRandomBoardLayout fischerLayout = new FischerRandomBoardLayout();
                System.out.println("Фигуры на первой горизонтали (a1-h1): " + fischerLayout.getBackRankLetters());
                System.out.println("R — ладья, N — конь, B — слон, Q — ферзь, K — король");
                return fischerLayout;
            }

            System.out.println("Введите 1 или 2:");
        }
    }

    public Cell readCellFromUser() {
        while (true) {
            System.out.println("Введите клетку (например, e2):");
            String userInput = scannerForReadingUserInput.nextLine().trim();

            if (userInput.length() != 2) {
                System.out.println("Неверный формат.");
                continue;
            }

            char columnLetter = userInput.charAt(0);
            char rowSymbol = userInput.charAt(1);

            Column selectedColumn = Column.getColumnByLetter(columnLetter);
            if (selectedColumn == null) {
                System.out.println("Неверный формат.");
                continue;
            }

            if (!Character.isDigit(rowSymbol)) {
                System.out.println("Неверный формат.");
                continue;
            }

            int selectedRow = Character.getNumericValue(rowSymbol);
            if (selectedRow < 1 || selectedRow > 8) {
                System.out.println("Неверный формат.");
                continue;
            }

            return new Cell(selectedColumn, selectedRow);
        }
    }

    public Cell askUserToChoosePieceCell(Side sideWhoMoves, Board board) {
        while (true) {
            System.out.println("Введите клетку фигуры, которой хотите сходить:");
            Cell chosenCell = readCellFromUser();

            if (board.isCellEmpty(chosenCell)) {
                System.out.println("Клетка пустая.");
                continue;
            }

            Piece chosenPiece = board.getPieceOnCell(chosenCell);
            if (chosenPiece.getPieceSide() != sideWhoMoves) {
                System.out.println("Это фигура соперника.");
                continue;
            }

            Set<Cell> possibleCells = chosenPiece.getPossibleCellsToMoveTo(board);
            if (possibleCells.size() == 0) {
                System.out.println("У этой фигуры нет доступных ходов.");
                continue;
            }

            return chosenCell;
        }
    }

    public Cell askUserToChooseTargetCell(Set<Cell> possibleTargetCells) {
        while (true) {
            System.out.println("Введите клетку, куда хотите сходить:");
            Cell chosenCell = readCellFromUser();

            if (!possibleTargetCells.contains(chosenCell)) {
                System.out.println("Эта фигура так сходить не может.");
                continue;
            }

            return chosenCell;
        }
    }

    public Move askUserForMove(Board board, Side sideWhoMoves, BoardPrinter boardPrinter) {
        while (true) {
            Cell selectedCell = askUserToChoosePieceCell(sideWhoMoves, board);
            Piece selectedPiece = board.getPieceOnCell(selectedCell);
            Set<Cell> possibleTargetCells = selectedPiece.getPossibleCellsToMoveTo(board);

            boardPrinter.printBoardAndHighlightPossibleMoves(board, selectedPiece);
            Cell targetCell = askUserToChooseTargetCell(possibleTargetCells);

            Move selectedMove = new Move(selectedCell, targetCell);
            if (!board.willKingBeSafeAfterThisMove(sideWhoMoves, selectedMove)) {
                System.out.println("Так ходить нельзя: ваш король окажется под боем.");
                continue;
            }

            return selectedMove;
        }
    }
}

import java.util.Random;

//случайная расстановка фигур для шахмат Фишера.
public class FischerRandomBoardLayout extends AbstractBoardLayout {
    private Random random = new Random();
    private String randomBackRankLetters;

    public FischerRandomBoardLayout() {
        this.randomBackRankLetters = generateRandomBackRankLetters();
    }

    @Override
    public String getBackRankLetters() {
        return randomBackRankLetters;
    }

    private String generateRandomBackRankLetters() {
        char[] squares = new char[8];

        int[] darkSquareIndexes = {0, 2, 4, 6};
        int[] lightSquareIndexes = {1, 3, 5, 7};
        squares[getRandomIndexFromArray(darkSquareIndexes)] = 'B';
        squares[getRandomIndexFromArray(lightSquareIndexes)] = 'B';

        squares[findRandomEmptySquareIndex(squares)] = 'Q';

        squares[findRandomEmptySquareIndex(squares)] = 'N';
        squares[findRandomEmptySquareIndex(squares)] = 'N';

        char[] remainingPieces = {'R', 'K', 'R'};
        int remainingPieceIndex = 0;

        for (int squareIndex = 0; squareIndex < squares.length; squareIndex++) {
            if (squares[squareIndex] == 0) {
                squares[squareIndex] = remainingPieces[remainingPieceIndex];
                remainingPieceIndex++;
            }
        }

        return new String(squares);
    }

    private int getRandomIndexFromArray(int[] indexes) {
        int randomPosition = random.nextInt(indexes.length);
        return indexes[randomPosition];
    }

    private int findRandomEmptySquareIndex(char[] squares) {
        int randomIndex = random.nextInt(squares.length);

        while (squares[randomIndex] != 0) {
            randomIndex = random.nextInt(squares.length);
        }

        return randomIndex;
    }
}

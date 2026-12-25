//классическая начальная расстановка фигур.
public class ClassicBoardLayout extends AbstractBoardLayout {
    @Override
    protected String getBackRankLetters() {
        return "RNBQKBNR";
    }
}

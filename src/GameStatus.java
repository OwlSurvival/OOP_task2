
public enum GameStatus {
    IN_PROGRESS("игра продолжается"),
    STALEMATE("пат, ничья"),
    WHITE_KING_IS_CHECKMATED("мат белому королю, победили чёрные"),
    BLACK_KING_IS_CHECKMATED("мат чёрному королю, победили белые");

    private String messageForUser;

    GameStatus(String messageForUser) {
        this.messageForUser = messageForUser;
    }

    public String getMessageForUser() {
        return messageForUser;
    }
}

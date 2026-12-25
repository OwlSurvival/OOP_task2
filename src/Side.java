//белые или чёрные.
public enum Side {
    WHITE,
    BLACK;

    public Side getOppositeSide() {
        if (this == WHITE) {
            return BLACK;
        }
        return WHITE;
    }
}

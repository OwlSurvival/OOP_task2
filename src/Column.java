//вертикали доски от A до H.
public enum Column {
    A, B, C, D, E, F, G, H;

    public static Column getColumnByLetter(char letter) {
        char upperLetter = Character.toUpperCase(letter);
        Column[] allColumns = Column.values();

        for (int i = 0; i < allColumns.length; i++) {
            if (allColumns[i].name().charAt(0) == upperLetter) {
                return allColumns[i];
            }
        }
        return null;
    }
}

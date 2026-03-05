public enum Status {
    EMPTY('~'),
    OCCUPIED('O'),
    HIT('X'),
    MISSED('M');

    private final char symbol;

    Status(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol(boolean hidden) {
        if (hidden && symbol == 'O') {
            return '~';
        }
        return symbol;
    }
}

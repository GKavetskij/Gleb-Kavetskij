/** Знак препинания. */
public class Punctuation extends Lexeme {
    private final Symbol symbol;

    public Punctuation(char c, boolean spaceBefore) {
        super(spaceBefore);
        this.symbol = new Symbol(c);
    }

    public Symbol getSymbol() { return symbol; }

    @Override
    public String toString() { return symbol.toString(); }
}


import java.util.ArrayList;
import java.util.List;

/** Слово — последовательность символов. */
public class Word extends Lexeme {
    private final List<Symbol> symbols = new ArrayList<>();

    public Word(String text, boolean spaceBefore) {
        super(spaceBefore);
        for (char c : text.toCharArray()) {
            symbols.add(new Symbol(c));
        }
    }

    public List<Symbol> getSymbols() { return symbols; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Symbol s : symbols) sb.append(s);
        return sb.toString();
    }
}
 
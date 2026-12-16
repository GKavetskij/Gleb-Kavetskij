import java.util.ArrayList;
import java.util.List;

/** Предложение — последовательность лексем. */
public class Sentence {
    private final List<Lexeme> lexemes = new ArrayList<>();

    public void add(Lexeme lexeme) { lexemes.add(lexeme); }

    public List<Lexeme> getLexemes() { return lexemes; }

    public boolean isEmpty() { return lexemes.isEmpty(); }

    /** Количество слов (знаки препинания не учитываются). */
    public int getWordCount() {
        int count = 0;
        for (Lexeme l : lexemes) {
            if (l instanceof Word) count++;
        }
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lexemes.size(); i++) {
            Lexeme l = lexemes.get(i);
            if (i > 0 && l.hasSpaceBefore()) sb.append(' ');
            sb.append(l);
        }
        return sb.toString();
    }
}

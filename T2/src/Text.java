import java.util.ArrayList;
import java.util.List;

/** Текст — последовательность абзацев. */
public class Text {
    private final List<Paragraph> paragraphs = new ArrayList<>();

    public void add(Paragraph paragraph) { paragraphs.add(paragraph); }

    public List<Paragraph> getParagraphs() { return paragraphs; }

    public List<Sentence> getAllSentences() {
        List<Sentence> result = new ArrayList<>();
        for (Paragraph p : paragraphs) result.addAll(p.getSentences());
        return result;
    }
}
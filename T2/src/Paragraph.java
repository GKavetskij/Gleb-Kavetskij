
import java.util.ArrayList;
import java.util.List;

/** Абзац — последовательность предложений. */
public class Paragraph {
    private final List<Sentence> sentences = new ArrayList<>();

    public void add(Sentence sentence) { sentences.add(sentence); }

    public List<Sentence> getSentences() { return sentences; }
}
 
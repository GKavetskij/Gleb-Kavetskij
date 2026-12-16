import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Разбор текста на абзацы, предложения, слова и знаки препинания. */
public class TextParser {
    // слово: буквы/цифры, допускаются внутренние дефис и апостроф
    private static final Pattern TOKEN = Pattern.compile(
            "(?<word>[\\p{L}\\p{N}]+(?:[-'’][\\p{L}\\p{N}]+)*)|(?<space> )|(?<punct>\\S)");

    public Text parse(String source) {
        Text text = new Text();
        for (String line : source.split("\\R")) {
            // табуляции и последовательности пробелов -> один пробел
            String normalized = line.replaceAll("[ \\t\\u00A0]+", " ").trim();
            if (normalized.isEmpty()) continue;
            text.add(parseParagraph(normalized));
        }
        return text;
    }

    private Paragraph parseParagraph(String line) {
        Paragraph paragraph = new Paragraph();
        Sentence current = new Sentence();
        Matcher m = TOKEN.matcher(line);
        boolean space = false;
        boolean endPending = false; // встретили . ! ? — предложение закончится после них

        while (m.find()) {
            if (m.group("space") != null) {
                space = true;
                continue;
            }
            if (m.group("word") != null) {
                if (endPending) {
                    paragraph.add(current);
                    current = new Sentence();
                    endPending = false;
                }
                current.add(new Word(m.group("word"), space));
            } else {
                char c = m.group("punct").charAt(0);
                boolean terminator = c == '.' || c == '!' || c == '?' || c == '…';
                if (endPending && !terminator && c != '"' && c != '»' && c != ')') {
                    paragraph.add(current);
                    current = new Sentence();
                    endPending = false;
                }
                current.add(new Punctuation(c, space));
                if (terminator) endPending = true;
            }
            space = false;
        }
        if (!current.isEmpty()) paragraph.add(current);
        return paragraph;
    }
}
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        String inputFile = args.length > 0 ? args[0] : "input.txt";
        String outputFile = args.length > 1 ? args[1] : "output.txt";

        String source = new String(Files.readAllBytes(Paths.get(inputFile)), StandardCharsets.UTF_8);
        Text text = new TextParser().parse(source);

        List<Sentence> sentences = new ArrayList<>(text.getAllSentences());
        // сортировка устойчивая: при равном числе слов сохраняется исходный порядок
        sentences.sort(Comparator.comparingInt(Sentence::getWordCount));

        List<String> lines = new ArrayList<>();
        for (Sentence s : sentences) {
            lines.add(s.toString());
        }
        Files.write(Paths.get(outputFile), lines, StandardCharsets.UTF_8);
        System.out.println("Готово: " + sentences.size() + " предложений записано в " + outputFile);
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main2A {

    private static final String RU_ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String EN_ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private static final Pattern SINGLE_CHAR_PATTERN = Pattern.compile(".", Pattern.DOTALL);

    private static Integer getAlphabetPosition(char ch) {
        char lower = Character.toLowerCase(ch);
        int ruIndex = RU_ALPHABET.indexOf(lower);
        if (ruIndex >= 0) {
            return ruIndex + 1;
        }
        int enIndex = EN_ALPHABET.indexOf(lower);
        if (enIndex >= 0) {
            return enIndex + 1;
        }
        return null;
    }

    // Способ 1: методы класса String + регулярные выражения
    public static String formatWithNumbersString(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        // Разбиваем строку на отдельные символы с помощью регулярного выражения
        String[] chars = text.split("(?=.)");
        List<String> topTokens = new ArrayList<>(chars.length);
        List<String> bottomTokens = new ArrayList<>(chars.length);

        for (String chStr : chars) {
            // Проверка регулярным выражением, что символ является буквой
            if (chStr.matches("\\p{L}")) {
                char ch = chStr.charAt(0);
                Integer pos = getAlphabetPosition(ch);
                String numStr = (pos != null) ? String.valueOf(pos) : "";
                // Ширина колонки подстраивается под самую длинную запись (букву или номер)
                int width = Math.max(1, numStr.length());

                topTokens.add(String.format("%-" + width + "s", chStr));
                bottomTokens.add(String.format("%-" + width + "s", numStr));
            } else {
                // Для пробелов и знаков препинания сохраняем символ вверху, внизу — пусто
                String displayChar = chStr.equals(" ") ? "·" : chStr;
                topTokens.add(displayChar);
                bottomTokens.add(" ".repeat(displayChar.length()));
            }
        }

        // Два пробела между элементами с помощью String.join / replaceAll
        String topLine = String.join("  ", topTokens).replaceAll("\\s+$", "");
        String bottomLine = String.join("  ", bottomTokens).replaceAll("\\s+$", "");
        return topLine + System.lineSeparator() + bottomLine;
    }

    // Способ 2: Stream API + регулярные выражения
    public static String formatWithNumbersStream(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        record Column(String top, String bottom) {}

        List<Column> columns = SINGLE_CHAR_PATTERN.matcher(text)
                .results()
                .map(matchResult -> {
                    String token = matchResult.group();
                    if (Pattern.matches("\\p{L}", token)) {
                        Integer pos = getAlphabetPosition(token.charAt(0));
                        String numStr = (pos != null) ? String.valueOf(pos) : "";
                        int width = Math.max(1, numStr.length());
                        return new Column(
                                String.format("%-" + width + "s", token),
                                String.format("%-" + width + "s", numStr)
                        );
                    }
                    String displayChar = token.equals(" ") ? "·" : token;
                    return new Column(displayChar, " ".repeat(displayChar.length()));
                })
                .toList();

        String topLine = columns.stream()
                .map(Column::top)
                .collect(Collectors.joining("  "))
                .replaceAll("\\s+$", "");

        String bottomLine = columns.stream()
                .map(Column::bottom)
                .collect(Collectors.joining("  "))
                .replaceAll("\\s+$", "");

        return topLine + System.lineSeparator() + bottomLine;
    }

    public static void main(String[] args) {
        String sample = "ВБА";
        System.out.println("String: ");
        System.out.println(formatWithNumbersString(sample));
        System.out.println("Stream: ");
        System.out.println(formatWithNumbersStream(sample));
    }
}
import java.util.Arrays;
import java.util.regex.Pattern;

public class Main12A {

    // Гласные (латиница + кириллица), регистр не важен ((?iu))
    private static final String VOWELS = "aeiouyаеёиоуыэюя";
    // Слово из 1 гласной или начинающееся и заканчивающееся гласной
    private static final String WORD_REGEX =
            "(?iu)(?:^|(?<=[^\\p{L}]))([" + VOWELS + "](?:[\\p{L}]*[" + VOWELS + "])?)(?=$|[^\\p{L}])";

    // 1) Методы класса String + регулярные выражения
    public static long countVowelWordsString(String poem) {
        if (poem == null || poem.isBlank()) {
            return 0;
        }
        // Оставляем только буквы и пробельные символы через String.replaceAll
        String onlyLettersAndSpaces = poem.replaceAll("[^\\p{L}\\s]+", " ").trim();
        if (onlyLettersAndSpaces.isEmpty()) {
            return 0;
        }

        String[] words = onlyLettersAndSpaces.split("\\s+");
        long count = 0;
        String singleVowelWordRegex = "(?iu)([" + VOWELS + "]([\\p{L}]*[" + VOWELS + "])?)";

        for (String word : words) {
            if (word.matches(singleVowelWordRegex)) {
                count++;
            }
        }
        return count;
    }

    // 2) Stream API + регулярные выражения
    public static long countVowelWordsStream(String poem) {
        if (poem == null || poem.isBlank()) {
            return 0;
        }
        Pattern pattern = Pattern.compile(WORD_REGEX);
        return pattern.matcher(poem)
                .results()
                .count();
    }

    public static void main(String[] args) {
        String poem = """
                ура
                окно ива дом
                """;

        System.out.println("String (количество): " + countVowelWordsString(poem));
        System.out.println("Stream (количество): " + countVowelWordsStream(poem));
    }
}
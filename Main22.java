import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;

public class Main22 {

    // функциональный интерфейс
    @FunctionalInterface
    interface StringReorganizer {
        String sortVowelsThenConsonants(String input);
    }

    private static final String VOWELS = "aeiouyаеёиоуыэюя";

    private static boolean isVowel(char ch) {
        return VOWELS.indexOf(Character.toLowerCase(ch)) >= 0;
    }

    private static String rearrange(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        List<Character> vowels = new ArrayList<>();
        List<Character> consonants = new ArrayList<>();

        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                if (isVowel(ch)) {
                    vowels.add(ch);
                } else {
                    consonants.add(ch);
                }
            }
        }

        Collections.sort(vowels);
        Collections.sort(consonants);

        StringBuilder result = new StringBuilder(vowels.size() + consonants.size());
        for (char c : vowels) {
            result.append(c);
        }
        for (char c : consonants) {
            result.append(c);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String text = "algorithm";

        // Способ 1: собственный функциональный интерфейс
        StringReorganizer customReorganizer = Main22::rearrange;

        // Способ 2: стандартный интерфейс UnaryOperator<String>
        UnaryOperator<String> standardReorganizer = Main22::rearrange;

        System.out.println("Исходная: " + text);
        System.out.println("Custom: " + customReorganizer.sortVowelsThenConsonants(text));
        System.out.println("Standard: " + standardReorganizer.apply(text));
    }
}
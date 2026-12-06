import java.util.Arrays;
import java.util.function.BiPredicate;

public class Main2 {

    // функциональный интерфейс
    @FunctionalInterface
    interface AnagramChecker {
        boolean isAnagram(String first, String second);
    }

    private static boolean checkAnagramStrings(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        char[] a = s1.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] b = s2.replaceAll("\\s+", "").toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        // Способ 1: собственный функциональный интерфейс
        AnagramChecker customChecker= Main2::checkAnagramStrings;

        // Способ 2: стандартный интерфейс BiPredicate<String, String>
        BiPredicate<String, String> standardChecker= Main2::checkAnagramStrings;

        System.out.println("Custom (listen/silent): " + customChecker.isAnagram("listen", "silent"));
        System.out.println("Standard (listen/silent): " + standardChecker.test("listen", "silent"));
        System.out.println("Custom (hello/world): " + customChecker.isAnagram("hello", "world"));
        System.out.println("Standard (hello/world): " + standardChecker.test("hello", "world"));
    }
}
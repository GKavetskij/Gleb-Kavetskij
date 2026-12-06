import java.util.Arrays;
import java.util.function.UnaryOperator;

public class Main12 {

    //функциональный интерфейс
    @FunctionalInterface
    interface ArrayFilter {
        int[] filterEvensToEnd(int[] input);
    }

    private static int[] moveEvensToZeroAtEnd(int[] arr) {
        int[] result = new int[arr.length];
        int index = 0;
        for (int value : arr) {
            if (value % 2 != 0) {
                result[index++] = value;
            }
        }
        // Остальные элементы в result уже равны 0 по умолчанию
        return result;
    }

    public static void main(String[] args) {
        int[] source = {1, 2, 3, 4, 5, 6, 7, 8};

        // Способ 1: собственный функциональный интерфейс
        ArrayFilter customFilter = Main12::moveEvensToZeroAtEnd;

        // Способ 2: стандартный интерфейс UnaryOperator<int[]>
        UnaryOperator<int[]> standardFilter = Main12::moveEvensToZeroAtEnd;

        System.out.println("Исходный: " + Arrays.toString(source));
        System.out.println("Custom: " + Arrays.toString(customFilter.filterEvensToEnd(source)));
        System.out.println("Standard: " + Arrays.toString(standardFilter.apply(source)));
    }
}
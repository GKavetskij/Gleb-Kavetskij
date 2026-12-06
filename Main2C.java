import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class Main2C {

    // Общая логика преобразования матрицы и обхода по спирали
    private static String transformAndReadSpiral(char[][] matrix) {
        int n = matrix.length;

        // 1. Поворот на 90° по часовой стрелке
        char[][] rotated = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[j][n - 1 - i] = matrix[i][j];
            }
        }

        // 2. Обмен 1-й строки с последней, 2-й с предпоследней и т.д.
        for (int i = 0; i < n / 2; i++) {
            char[] temp = rotated[i];
            rotated[i] = rotated[n - 1 - i];
            rotated[n - 1 - i] = temp;
        }

        // 3. Обмен 1-го столбца со 2-м, 3-го с 4-м и т.д.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j + 1 < n; j += 2) {
                char temp = rotated[i][j];
                rotated[i][j] = rotated[i][j + 1];
                rotated[i][j + 1] = temp;
            }
        }

        // 4. Обход по спирали по часовой стрелке с левого верхнего угла
        StringBuilder spiral = new StringBuilder(n * n);
        int top = 0, bottom = n - 1, left = 0, right = n - 1;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                spiral.append(rotated[top][j]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                spiral.append(rotated[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    spiral.append(rotated[bottom][j]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    spiral.append(rotated[i][left]);
                }
                left++;
            }
        }

        return spiral.toString();
    }

    // Способ 1: методы String + регулярные выражения
    public static String encryptString(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Текст не должен быть пустым");
        }
        int n = (int) Math.sqrt(text.length());
        // Проверка регулярным выражением, что длина строки строго равна n * n
        if (!text.matches("(?s).{" + (n * n) + "}")) {
            throw new IllegalArgumentException("Длина текста должна быть квадратом натурального числа (n^2)");
        }

        // Разбиваем строку на n строк по n символов с помощью regex lookbehind
        String[] rows = text.split("(?s)(?<=\\G.{" + n + "})");
        char[][] matrix = new char[n][n];
        for (int i = 0; i < n; i++) {
            matrix[i] = rows[i].toCharArray();
        }

        return transformAndReadSpiral(matrix);
    }

    // Способ 2: Stream API + регулярные выражения
    public static String encryptStream(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Текст не должен быть пустым");
        }
        int n = (int) Math.sqrt(text.length());
        if (!Pattern.matches("(?s).{" + (n * n) + "}", text)) {
            throw new IllegalArgumentException("Длина текста должна быть квадратом натурального числа (n^2)");
        }

        // Нарезаем строку на строки матрицы длины n через Matcher.results()
        List<String> rows = Pattern.compile("(?s).{" + n + "}")
                .matcher(text)
                .results()
                .map(m -> m.group())
                .toList();

        char[][] matrix = IntStream.range(0, n)
                .mapToObj(i -> rows.get(i).toCharArray())
                .toArray(char[][]::new);

        return transformAndReadSpiral(matrix);
    }

    public static void main(String[] args) {
        // Пример текста длиной 16 символов (4x4)
        String text = "ШИФРОВАНИЕ_ТЕКСТ";

        System.out.println("Исходный: " + text);
        System.out.println("String: " + encryptString(text));
        System.out.println("Stream: " + encryptStream(text));
    }
}
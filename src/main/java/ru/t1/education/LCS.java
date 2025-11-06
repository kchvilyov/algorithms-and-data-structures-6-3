package ru.t1.education;

/**
 * Класс для поиска наибольшей общей подпоследовательности
 * (LCS - Longest Common Subsequence)
 * с использованием массива dp размером [str1length][str2length]
 */
public class LCS {

    /**
     * Находит наибольшую общую подпоследовательность двух строк.
     * Используется динамическое программирование с таблицей dp
     * размером [str1length][str2length].
     *
     * @param str1 первая строка
     * @param str2 вторая строка
     * @return строка — наибольшая общая подпоследовательность
     */
    public static String findLCS(String str1, String str2) {
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);

        if (str1 == null || str2 == null || str1.isEmpty() || str2.isEmpty()) {
            System.out.println("Строки не могут быть пустыми или null");
            return "";
        }

        int str1length = str1.length();
        int str2length = str2.length();

        // Таблица динамического программирования:
        // ✅ Массив dp размером [str1length][str2length]
        // — длина наибольшей общей подпоследовательности символов
        int[][] dp = new int[str1length][str2length];

        // Заполняем dp[i][j] — длина LCS для str1[0..i] и str2[0..j]
        for (int str1index = 0; str1index < str1length; str1index++) {
            for (int str2index = 0; str2index < str2length; str2index++) {
                if (str1.charAt(str1index) == str2.charAt(str2index)) {
                    if (str1index == 0 || str2index == 0) {
                        dp[str1index][str2index] = 1;
                    } else {
                        dp[str1index][str2index] = dp[str1index - 1][str2index - 1] + 1;
                    }
                } else {
                    int fromTop = (str1index > 0) ? dp[str1index - 1][str2index] : 0;
                    int fromLeft = (str2index > 0) ? dp[str1index][str2index - 1] : 0;
                    dp[str1index][str2index] = Math.max(fromTop, fromLeft);
                }
            }
        }

        // Вывод таблицы dp
        System.out.print("   ");
        for (int j = 0; j < str2length; j++) {
            System.out.printf("  %c ", str2.charAt(j));
        }
        System.out.println();

        for (int i = 0; i < str1length; i++) {
            System.out.printf(" %c ", str1.charAt(i));
            for (int j = 0; j < str2length; j++) {
                System.out.printf("%3d ", dp[i][j]);
            }
            System.out.println();
        }

        System.out.println("Длина наибольшей общей подпоследовательности: " + dp[str1length - 1][str2length - 1]);

        // Восстановление LCS
        StringBuilder lcs = new StringBuilder();
        int i = str1length - 1, j = str2length - 1;

        while (i >= 0 && j >= 0) {
            if (str1.charAt(i) == str2.charAt(j)) {
                lcs.append(str1.charAt(i));
                i--;
                j--;
            } else {
                int top = (i > 0) ? dp[i - 1][j] : 0;
                int left = (j > 0) ? dp[i][j - 1] : 0;
                if (top >= left) {
                    i--;
                } else {
                    j--;
                }
            }
        }

        // Разворачиваем результат
        String result = lcs.reverse().toString();
        System.out.println("Наибольшая общая подпоследовательность: " + result);
        return result;
    }

    // Точка входа
    public static void main(String[] args) {
        String str1 = "AGGTAB";
        String str2 = "GXTXAYB";
        System.out.println("LCS: \"" + findLCS(str1, str2) + "\"");
    }
}
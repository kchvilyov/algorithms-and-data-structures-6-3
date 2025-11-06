package ru.t1.education;

/**
 * Класс для поиска наибольшей общей подпоследовательности
 * (LCS - Longest Common Subsequence)
 * двух строк с использованием динамического программирования.
 */
public class LCS {

    /**
     * Находит наибольшую общую подпоследовательность двух строк.
     * Используется классический алгоритм динамического программирования:
     * 1. Построение таблицы `dp[i][j]` — длина LCS префиксов `str1[0..i-1]` и `str2[0..j-1]`
     * 2. Восстановление самой подпоследовательности путём обратного прохода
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

        // Таблица динамического программирования
        // dp[i][j] — длина наибольшей общей подпоследовательности символов
        // для подстрок str1[0..i-1] и str2[0..j-1]
        int[][] dp = new int[str1length + 1][str2length + 1];

        // Построение таблицы dp снизу вверх
        for (int str1index = 1; str1index <= str1length; str1index++) {
            for (int str2index = 1; str2index <= str2length; str2index++) {
                if (str1.charAt(str1index - 1) == str2.charAt(str2index - 1)) {
                    dp[str1index][str2index] = dp[str1index - 1][str2index - 1] + 1;
                } else {
                    dp[str1index][str2index] = Math.max(dp[str1index - 1][str2index], dp[str1index][str2index - 1]);
                }
            }
        }

        for (int rowNumber = 0; rowNumber < dp.length; rowNumber++) {
            if (rowNumber == 0) {
                System.out.print("12");
                for (int cellNumber = 0; cellNumber < dp[rowNumber].length - 1; cellNumber++) {
                    System.out.print(" " + cellNumber + str2.charAt(cellNumber));
                }
                System.out.println();
            }

            int[] row = dp[rowNumber];
            System.out.print((rowNumber >= str1.length()) ? "  " : Integer.valueOf(rowNumber).toString() + str1.charAt(rowNumber));
            for (int cell : row) {
                System.out.print(" " + cell + " ");
            }
            System.out.println();
        }
        System.out.println("Длина наибольшей общей подпоследовательности dp[" + str1length + "][" + str2length + "]:" + dp[str1length][str2length]);
        // Восстановление наибольшей общей подпоследовательности
        // (LCS - Longest Common Subsequence) из таблицы dp
        StringBuilder lcs = new StringBuilder();
        int i = str1length, j = str2length;
        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                lcs.append(str1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        // Поскольку мы двигались с конца, нужно развернуть строку
        String res = lcs.reverse().toString();
        System.out.println("Наибольшая общая подпоследовательность: " + res);
        return res;
    }

    // Точка входа для запуска — пример использования
    public static void main(String[] args) {
        String str1 = "AGGTAB";
        String str2 = "GXTXAYB";
        System.out.println("LCS of " + str1 + " and " + str2 + " is: " + findLCS(str1, str2));
    }
}

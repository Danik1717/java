package org.example;

import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/*
 * Вариант А, задание 26.
 * Строка состоит из упорядоченных чисел от 0 до 100000, записанных подряд
 * без пробелов. Определить, что будет подстрокой от позиции n до m.
 * Решить задачу с помощью методов String и с помощью Stream.
 * Обязательно использовать регулярные выражения.
 */
public class TaskA26 {
    private static final int MAX_NUMBER = 100_000;

    public static String getSubstringWithString(int n, int m) {
        StringBuilder sb = new StringBuilder(MAX_NUMBER);
        for (int i = 0; i <= MAX_NUMBER; i++) {
            sb.append(i);
        }
        String source = sb.toString();
        validateRange(n, m, source.length());

        int length = m - n + 1;
        String regex = "^.{" + n + "}(.{" + length + "}).*";
        return source.replaceFirst(regex, "$1");
    }

    public static String getSubstringWithStream(int n, int m) {
        String source = IntStream.rangeClosed(0, MAX_NUMBER)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining());
        validateRange(n, m, source.length());

        int length = m - n + 1;
        Pattern pattern = Pattern.compile("^.{" + n + "}(.{" + length + "})");
        return pattern.matcher(source)
                .results()
                .map(matchResult -> matchResult.group(1))
                .findFirst()
                .orElse("");
    }

    private static void validateRange(int n, int m, int totalLength) {
        if (n < 0 || m < n || m >= totalLength) {
            throw new IllegalArgumentException("Invalid range: [" + n + ", " + m + "]");
        }
    }
}

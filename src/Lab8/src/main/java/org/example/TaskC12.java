package org.example;

import java.util.regex.Pattern;

//*
// * Вариант C, задание 12.
// * Пусть текст содержит миллион символов, необходимо сформировать из них
// * строку путем конкатенации. Определить время работы кода.
// * Ускорить процесс, используя класс StringBuilder.
// * Решить задачу с помощью методов String и с помощью Stream.
// * Обязательно использовать регулярные выражения.
// */
public class TaskC12 {
    private static final String BETWEEN_CHARACTERS = "";
    private static final Pattern CHARACTER_BOUNDARIES = Pattern.compile(BETWEEN_CHARACTERS);

    public String concatenateWithString(String text) {
        String result = "";
        for (String character : text.split(BETWEEN_CHARACTERS)) {
            result = result.concat(character);
        }
        return result;
    }

    public String buildWithString(String text) {
        StringBuilder result = new StringBuilder(text.length());
        for (String character : text.split(BETWEEN_CHARACTERS)) {
            result.append(character);
        }
        return result.toString();
    }

    public String concatenateWithStream(String text) {
        return CHARACTER_BOUNDARIES.splitAsStream(text).reduce("", String::concat);
    }

    public String buildWithStream(String text) {
        return CHARACTER_BOUNDARIES.splitAsStream(text)
                .collect(() -> new StringBuilder(text.length()), StringBuilder::append, StringBuilder::append)
                .toString();
    }
}

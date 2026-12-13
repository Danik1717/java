package org.example;

import java.util.Arrays;

/*
 * Вариант А, задание 12.
 * В стихотворении найти количество слов, начинающихся и заканчивающихся
 * гласной буквой.
 * Решить задачу с помощью методов String и с помощью Stream.
 * Обязательно использовать регулярные выражения.
 */
public class TaskA12 {
    private static final String WORD_SEPARATOR = "[^a-zA-Zа-яА-ЯёЁ'’-]+";
    private static final String WORD_EDGE_PUNCTUATION = "^['’-]+|['’-]+$";
    private static final String VOWELS = "aeiouAEIOUаеёиоуыэюяАЕЁИОУЫЭЮЯ";

    public long countWithString(String poem) {
        long count = 0;
        for (String token : poem.split(WORD_SEPARATOR)) {
            if (hasVowelEnds(token)) {
                count++;
            }
        }
        return count;
    }

    public long countWithStream(String poem) {
        return Arrays.stream(poem.split(WORD_SEPARATOR))
                .filter(this::hasVowelEnds)
                .count();
    }

    private boolean hasVowelEnds(String token) {
        String word = token.replaceAll(WORD_EDGE_PUNCTUATION, "");
        return !word.isEmpty()
                && VOWELS.indexOf(word.charAt(0)) >= 0
                && VOWELS.indexOf(word.charAt(word.length() - 1)) >= 0;
    }
}

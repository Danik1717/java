package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/*
 * Задание 12.
 * Из текста удалить все слова заданной длины, начинающиеся на согласную букву.
 * Прочитать исходный текст из текстового файла и записать результат в текстовый файл.
 * Предварительно разобрать текст на составные части с помощью классов
 * «Символ», «Слово», «Предложение», «Абзац», «Лексема», «Знак препинания» и др.
 * При формировании текста заменить табуляции и последовательности пробелов
 * одним пробелом.
 */
public class Task12TextFilter {
    public String removeWords(String text, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Word length must be positive.");
        }
        Text parsedText = Text.parse(text);
        return parsedText.removeConsonantWords(length);
    }

    public void processFile(Path input, Path output, int length) throws IOException {
        String text = Files.readString(input);
        String result = removeWords(text, length);
        Files.writeString(output, result);
    }
}

package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.IllformedLocaleException;
import java.util.Locale;

/*
 * В файле записаны N чисел с плавающей запятой с указанием локали каждого числа.
 * Прочитать и проверить записи, преобразовать числа, найти сумму и среднее.
 * Создать собственное исключение и обработать ошибки чтения, формата, диапазона и памяти.
 */
final class LocalizedNumbers {
    private static final BigDecimal MAX_VALUE = new BigDecimal(Double.MAX_VALUE);

    static Summary read(Path file) throws IOException, InvalidNumberFileException {
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            int count = readCount(reader.readLine());
            BigDecimal sum = BigDecimal.ZERO;
            for (int index = 0; index < count; index++) {
                sum = sum.add(parseNumber(reader.readLine(), index + 2L));
            }
            if (reader.readLine() != null) {
                throw new InvalidNumberFileException(count + 2L, "more records than declared");
            }
            BigDecimal average = sum.divide(BigDecimal.valueOf(count), MathContext.DECIMAL128);
            return new Summary(sum, average);
        }
    }

    private static int readCount(String header) throws InvalidNumberFileException {
        if (header != null) {
            try {
                int count = Integer.parseInt(header.strip());
                if (count > 0) {
                    return count;
                }
            } catch (NumberFormatException exception) {
                throw new InvalidNumberFileException(1, "expected a positive record count");
            }
        }
        throw new InvalidNumberFileException(1, "expected a positive record count");
    }

    private static BigDecimal parseNumber(String line, long lineNumber) throws InvalidNumberFileException {
        if (line == null || line.isBlank()) {
            throw new InvalidNumberFileException(lineNumber, "number record is missing");
        }
        String[] fields = line.strip().split("\\s+", 2);
        if (fields.length != 2) {
            throw new InvalidNumberFileException(lineNumber, "expected a locale and a number");
        }

        Locale locale;
        try {
            locale = new Locale.Builder().setLanguageTag(fields[0]).build();
        } catch (IllformedLocaleException exception) {
            throw new InvalidNumberFileException(lineNumber, "invalid locale: " + fields[0]);
        }
        if (locale.getLanguage().isEmpty()) {
            throw new InvalidNumberFileException(lineNumber, "locale must specify a language");
        }

        DecimalFormat format = (DecimalFormat) NumberFormat.getNumberInstance(locale);
        format.setParseBigDecimal(true);
        format.setStrict(true);
        ParsePosition position = new ParsePosition(0);
        Number parsed = format.parse(fields[1], position);
        if (!(parsed instanceof BigDecimal value) || position.getIndex() != fields[1].length()) {
            throw new InvalidNumberFileException(lineNumber, "invalid number for " + fields[0] + ": " + fields[1]);
        }
        if (value.signum() == 0) {
            return BigDecimal.ZERO;
        }
        if (value.abs().compareTo(MAX_VALUE) > 0 || value.doubleValue() == 0.0) {
            throw new InvalidNumberFileException(lineNumber, "number is outside the double range");
        }
        return value;
    }

    record Summary(BigDecimal sum, BigDecimal average) {
    }
}

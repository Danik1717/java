package org.example;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

record Text(List<Paragraph> paragraphs) {
    static Text parse(String input) {
        String[] parts = input.splitWithDelimiters("\\R", -1);
        List<Paragraph> paragraphs = new ArrayList<>();
        for (int i = 0; i < parts.length; i += 2) {
            String lineBreak = i + 1 < parts.length ? parts[i + 1] : "";
            String line = parts[i].replaceAll("[ \\t]+", " ");
            paragraphs.add(Paragraph.parse(line, lineBreak));
        }
        return new Text(paragraphs);
    }

    String removeConsonantWords(int length) {
        StringBuilder result = new StringBuilder();
        for (Paragraph paragraph : paragraphs) {
            paragraph.appendFiltered(result, length);
        }
        return result.toString();
    }

    record Paragraph(List<Sentence> sentences, String lineBreak) {
        static Paragraph parse(String line, String lineBreak) {
            BreakIterator boundaries = BreakIterator.getSentenceInstance(Locale.ROOT);
            boundaries.setText(line);
            List<Sentence> sentences = new ArrayList<>();
            int start = boundaries.first();
            for (int end = boundaries.next(); end != BreakIterator.DONE; end = boundaries.next()) {
                sentences.add(Sentence.parse(line.substring(start, end)));
                start = end;
            }
            return new Paragraph(sentences, lineBreak);
        }

        void appendFiltered(StringBuilder result, int length) {
            int paragraphStart = result.length();
            boolean spacePending = false;
            boolean removedWord = false;
            for (Sentence sentence : sentences) {
                for (Lexeme lexeme : sentence.lexemes()) {
                    if (lexeme instanceof Word word && word.matches(length)) {
                        removedWord = true;
                        continue;
                    }

                    String value = lexeme.value();
                    if (value.equals(" ")) {
                        spacePending = true;
                        continue;
                    }

                    boolean atStart = result.length() == paragraphStart;
                    boolean beforeClosingPunctuation = lexeme instanceof Punctuation punctuation
                            && punctuation.closesPrevious();
                    boolean extraSpace = removedWord && (atStart || beforeClosingPunctuation);
                    if (spacePending && !extraSpace) {
                        result.append(' ');
                    }
                    result.append(value);
                    spacePending = false;
                    removedWord = false;
                }
            }
            if (spacePending && !removedWord) {
                result.append(' ');
            }
            result.append(lineBreak);
        }
    }

    record Sentence(List<Lexeme> lexemes) {
        private static final Pattern TOKEN = Pattern.compile(
                "\\p{L}[\\p{L}\\p{M}]*(['’-]\\p{L}[\\p{L}\\p{M}]*)*|.", Pattern.DOTALL);

        static Sentence parse(String sentence) {
            Matcher matcher = TOKEN.matcher(sentence);
            List<Lexeme> lexemes = new ArrayList<>();
            while (matcher.find()) {
                lexemes.add(Lexeme.of(matcher.group()));
            }
            return new Sentence(lexemes);
        }
    }

    sealed interface Lexeme permits Word, Punctuation, Symbol {
        String value();

        static Lexeme of(String value) {
            int first = value.codePointAt(0);
            if (Character.isLetter(first)) {
                return new Word(value);
            }
            return switch (Character.getType(first)) {
                case Character.CONNECTOR_PUNCTUATION, Character.DASH_PUNCTUATION,
                     Character.START_PUNCTUATION, Character.END_PUNCTUATION,
                     Character.INITIAL_QUOTE_PUNCTUATION, Character.FINAL_QUOTE_PUNCTUATION,
                     Character.OTHER_PUNCTUATION -> new Punctuation(value);
                default -> new Symbol(value);
            };
        }
    }

    record Word(String value) implements Lexeme {
        private static final String CONSONANTS = "bcdfghjklmnpqrstvwxyzбвгджзйклмнпрстфхцчшщ";

        boolean matches(int length) {
            int first = Character.toLowerCase(value.codePointAt(0));
            return CONSONANTS.indexOf(first) >= 0
                    && value.codePoints().filter(Character::isLetter).count() == length;
        }
    }

    record Punctuation(String value) implements Lexeme {
        boolean closesPrevious() {
            return ".,!?;:%…)]}»”".contains(value);
        }
    }

    record Symbol(String value) implements Lexeme {
    }
}

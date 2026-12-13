package org.example;

import java.util.function.UnaryOperator;

public class Main {
    static void main() {
        String text = "Java text\n".repeat(100_000);
        TaskC12 task = new TaskC12();
        System.out.println("Characters: " + text.length());
        measure("StringBuilder", text, task::buildWithString);
        measure("Stream with StringBuilder", text, task::buildWithStream);
        measure("String concat", text, task::concatenateWithString);
        measure("Stream concat", text, task::concatenateWithStream);
    }

    private static void measure(String label, String text, UnaryOperator<String> operation) {
        System.out.println("Measuring " + label + "...");
        long start = System.nanoTime();
        String result = operation.apply(text);
        long elapsed = System.nanoTime() - start;
        if (!text.equals(result)) {
            throw new IllegalStateException(label + " changed the text.");
        }
        System.out.printf("%s: %.2f ms%n", label, elapsed / 1_000_000.0);
    }
}

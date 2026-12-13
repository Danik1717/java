package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            runExample();
            return;
        }
        if (args.length != 3) {
            System.err.println("Usage: <input.txt> <output.txt> <word-length> (or run without arguments for the example)");
            return;
        }
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        int length = Integer.parseInt(args[2]);
        new Task12TextFilter().processFile(input, output, length);
    }

    private static void runExample() throws IOException {
        Path labDirectory = Path.of("src", "Lab9");
        if (!Files.isRegularFile(labDirectory.resolve("input.txt"))) {
            labDirectory = Path.of(".");
        }
        Path outputDirectory = Files.createDirectories(labDirectory.resolve("target"));
        Path output = outputDirectory.resolve("output.txt");
        new Task12TextFilter().processFile(labDirectory.resolve("input.txt"), output, 3);
        System.out.println("Result: " + output.toAbsolutePath().normalize());
    }
}

package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Usage: Lab10 [input.txt]");
            System.exit(1);
        }

        try {
            Path example = Path.of("src", "Lab10", "input.txt");
            Path input = args.length == 1 ? Path.of(args[0])
                    : Files.isRegularFile(example) ? example : Path.of("input.txt");
            LocalizedNumbers.Summary summary = LocalizedNumbers.read(input);
            System.out.println("Sum: " + summary.sum().stripTrailingZeros().toPlainString());
            System.out.println("Average: " + summary.average().stripTrailingZeros().toPlainString());
            return;
        } catch (NoSuchFileException exception) {
            System.err.println("File not found: " + exception.getFile());
        } catch (InvalidNumberFileException exception) {
            System.err.println(exception.getMessage());
        } catch (IOException exception) {
            System.err.println("Could not read the file: " + exception.getMessage());
        } catch (OutOfMemoryError error) {
            System.err.println("Not enough memory to process the file.");
        }
        System.exit(1);
    }
}

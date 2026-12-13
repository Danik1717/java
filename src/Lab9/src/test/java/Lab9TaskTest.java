import org.example.Task12TextFilter;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;

public class Lab9TaskTest {
    private final Task12TextFilter task = new Task12TextFilter();

    @Test
    public void removesOnlyConsonantStartingWordsOfTheRequestedLength() {
        String input = "Код\t  это код, а Класс остаётся.\r\n\r\ncat an owl, DOG and Java.\r\n";
        String expected = "это, а Класс остаётся.\r\n\r\nan owl, and Java.\r\n";

        assertEquals(task.removeWords(input, 3), expected);
        assertEquals(task.removeWords("Мир   Text!", 8), "Мир Text!");
        assertEquals(task.removeWords("cat dog", 3), "");
        assertEquals(task.removeWords("", 3), "");
        expectThrows(IllegalArgumentException.class, () -> task.removeWords("Текст", 0));
    }

    @Test
    public void readsAndWritesUtf8TextFiles() throws IOException {
        Path directory = Files.createTempDirectory("lab9");
        Path input = directory.resolve("input.txt");
        Path output = directory.resolve("output.txt");
        try {
            Files.writeString(input, "Код\tи API.");
            task.processFile(input, output, 3);
            assertEquals(Files.readString(output), "и API.");
        } finally {
            Files.deleteIfExists(output);
            Files.deleteIfExists(input);
            Files.delete(directory);
        }
    }
}

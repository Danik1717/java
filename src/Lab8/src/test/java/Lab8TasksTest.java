import org.example.TaskA12;
import org.example.TaskA26;
import org.example.TaskC12;
import org.testng.annotations.Test;

import java.util.function.UnaryOperator;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;

public class Lab8TasksTest {
    private final TaskC12 taskC12 = new TaskC12();

    @Test
    public void countsWordsWithVowelsAtBothEnds() {
        TaskA12 task = new TaskA12();
        String poem = "«Окно», ёлка, an apple; I.\nИз-за туч.";

        assertEquals(task.countWithString(poem), 5L);
        assertEquals(task.countWithStream(poem), 5L);
        assertEquals(task.countWithString("!?"), 0L);
        assertEquals(task.countWithStream(""), 0L);
    }

    @Test
    public void concatenatesTextWithString() {
        assertC12PreservesText(taskC12::concatenateWithString);
    }

    @Test
    public void buildsTextWithStringBuilderInLoop() {
        assertC12PreservesText(taskC12::buildWithString);
    }

    @Test
    public void concatenatesTextWithStream() {
        assertC12PreservesText(taskC12::concatenateWithStream);
    }

    @Test
    public void buildsTextWithStringBuilderInStream() {
        assertC12PreservesText(taskC12::buildWithStream);
    }

    @Test
    public void rebuildsOneMillionCharactersWithStringBuilder() {
        String text = "Java text\n".repeat(100_000);

        assertEquals(taskC12.buildWithString(text), text);
        assertEquals(taskC12.buildWithStream(text), text);
    }

    @Test
    public void extractsFirstDigit() {
        assertA26Substring(0, 0, "0");
    }

    @Test
    public void extractsAcrossNumberBoundaries() {
        assertA26Substring(8, 12, "89101");
    }

    @Test
    public void extractsLastNumber() {
        assertA26Substring(488_890, 488_895, "100000");
    }

    @Test
    public void extractsLastDigit() {
        assertA26Substring(488_895, 488_895, "0");
    }

    @Test
    public void rejectsNegativeStart() {
        assertInvalidA26Range(-1, 0);
    }

    @Test
    public void rejectsReversedRange() {
        assertInvalidA26Range(2, 1);
    }

    @Test
    public void rejectsEndBeyondLastDigit() {
        assertInvalidA26Range(0, 488_896);
    }

    private void assertC12PreservesText(UnaryOperator<String> rebuild) {
        for (String input : new String[]{"", "A", " \t\r\n ", " \tJava\r\nЁ 😀 ", "abba-42!".repeat(128)}) {
            assertEquals(rebuild.apply(input), input, "Input length: " + input.length());
        }
    }

    private void assertA26Substring(int start, int end, String expected) {
        assertEquals(TaskA26.getSubstringWithString(start, end), expected);
        assertEquals(TaskA26.getSubstringWithStream(start, end), expected);
    }

    private void assertInvalidA26Range(int start, int end) {
        expectThrows(IllegalArgumentException.class, () -> TaskA26.getSubstringWithString(start, end));
        expectThrows(IllegalArgumentException.class, () -> TaskA26.getSubstringWithStream(start, end));
    }
}

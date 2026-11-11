import org.example.Task12ArrayFilter;
import org.example.Task26PrimeGenerator;
import org.example.Task4Divisibility;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Lab7TasksTest {

    private Task4Divisibility task4;
    private Task12ArrayFilter task12;
    private Task26PrimeGenerator task26;

    @BeforeClass
    public void setUp() {
        task4 = new Task4Divisibility();
        task12 = new Task12ArrayFilter();
        task26 = new Task26PrimeGenerator();
    }

    @Test
    public void testTask4CustomInterface() {
        Assert.assertTrue(task4.checkWithCustomInterface(26));
        Assert.assertTrue(task4.checkWithCustomInterface(0));
        Assert.assertTrue(task4.checkWithCustomInterface(-39));
        Assert.assertFalse(task4.checkWithCustomInterface(14));
    }

    @Test
    public void testTask4BuiltInInterface() {
        Assert.assertTrue(task4.checkWithBuiltInInterface(13));
        Assert.assertTrue(task4.checkWithBuiltInInterface(169));
        Assert.assertFalse(task4.checkWithBuiltInInterface(25));
    }

    @Test
    public void testTask12CustomInterface() {
        int[] input = {1, 2, 3, 4, 5, 6};
        int[] expected = {1, 3, 5, 0, 0, 0};
        Assert.assertEquals(task12.processWithCustomInterface(input), expected);
    }

    @Test
    public void testTask12BuiltInInterfaceWithNegativeNumbers() {
        int[] input = {-2, -3, 4, -5, 8};
        int[] expected = {-3, -5, 0, 0, 0};
        Assert.assertEquals(task12.processWithBuiltInInterface(input), expected);
    }

    @Test
    public void testTask12AllEvenNumbers() {
        int[] input = {2, 4, 6};
        int[] expected = {0, 0, 0};
        Assert.assertEquals(task12.processWithCustomInterface(input), expected);
        Assert.assertEquals(task12.processWithBuiltInInterface(input), expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTask12ThrowsOnNull() {
        task12.processWithCustomInterface(null);
    }

    @Test
    public void testTask26CustomInterface() {
        int[] expected = {2, 3, 5, 7, 11, 13, 17};
        Assert.assertEquals(task26.generateWithCustomInterface(7), expected);
    }

    @Test
    public void testTask26BuiltInInterface() {
        int[] expected = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        Assert.assertEquals(task26.generateWithBuiltInInterface(10), expected);
    }

    @Test
    public void testTask26ZeroCount() {
        Assert.assertEquals(task26.generateWithCustomInterface(0), new int[0]);
        Assert.assertEquals(task26.generateWithBuiltInInterface(0), new int[0]);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTask26ThrowsOnNegativeCount() {
        task26.generateWithBuiltInInterface(-5);
    }
}
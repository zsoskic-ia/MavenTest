import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class MavenTestMainTest {

    @Test
    public void add_shouldSumTwoNumbers() {
        int result = MavenTestMain.add(2, 3);
        assertEquals(result, 5);
    }

    @Test
    public void isEven_shouldReturnTrueForEvenNumber() {
        assertTrue(MavenTestMain.isEven(4));
    }

    @Test
    public void isEven_shouldReturnFalseForOddNumber() {
        assertFalse(MavenTestMain.isEven(5));
    }
}

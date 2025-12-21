import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

@Epic("Maven + TestNG demo")
@Feature("MavenTestMain utility methods")
public class MavenTestMainTest {

    @Test
    @Story("Add two numbers")
    @Description("Verifies that add(2,3) returns 5.")
    public void add_shouldSumTwoNumbers() {
        int result = MavenTestMain.add(2, 3);
        assertEquals(result, 5);
    }

    @Test
    @Story("Even number detection")
    public void isEven_shouldReturnTrueForEvenNumber() {
        assertTrue(MavenTestMain.isEven(4));
    }

    @Test
    @Story("Even number detection")
    public void isEven_shouldReturnFalseForOddNumber() {
        assertFalse(MavenTestMain.isEven(5));
    }
}
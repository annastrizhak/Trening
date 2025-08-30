import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class NumberComparatorTestNGTest {

    // --- DataProvider для compare ---
    @DataProvider(name = "compareData")
    public Object[][] compareData() {
        return new Object[][]{
                {5, 5, 0},    // Равны
                {10, 5, 1},   // a > b (ожидаем положительный результат)
                {5, 10, -1},  // a < b (ожидаем отрицательный результат)
                {-5, -5, 0},
                {-10, 5, -1},
                {5, -10, 1}
        };
    }

    @Test(dataProvider = "compareData", description = "Проверка метода compare")
    public void testCompare(int a, int b, int expectedSign) {
        int actualResult = NumberComparator.compare(a, b);
        if (expectedSign == 0) {
            assertEquals(actualResult, 0, "Сравнение " + a + " и " + b + " должно быть 0");
        } else if (expectedSign > 0) {
            assertTrue(actualResult > 0, "Сравнение " + a + " и " + b + " должно быть > 0");
        } else {
            assertTrue(actualResult < 0, "Сравнение " + a + " и " + b + " должно быть < 0");
        }
    }

    // --- DataProvider для areEqual ---
    @DataProvider(name = "areEqualData")
    public Object[][] areEqualData() {
        return new Object[][]{
                {5, 5, true},
                {10, 5, false},
                {-7, -7, true},
                {0, 1, false}
        };
    }

    @Test(dataProvider = "areEqualData", description = "Проверка метода areEqual")
    public void testAreEqual(int a, int b, boolean expected) {
        assertEquals(NumberComparator.areEqual(a, b), expected, "Проверка равенства " + a + " и " + b);
    }

    // --- DataProvider для isGreaterThan ---
    @DataProvider(name = "isGreaterThanData")
    public Object[][] isGreaterThanData() {
        return new Object[][]{
                {10, 5, true},
                {5, 10, false},
                {5, 5, false},
                {-5, -10, true},
                {-10, -5, false}
        };
    }

    @Test(dataProvider = "isGreaterThanData", description = "Проверка метода isGreaterThan")
    public void testIsGreaterThan(int a, int b, boolean expected) {
        assertEquals(NumberComparator.isGreaterThan(a, b), expected, "Проверка " + a + " > " + b);
    }

    // --- DataProvider для isLessThan ---
    @DataProvider(name = "isLessThanData")
    public Object[][] isLessThanData() {
        return new Object[][]{
                {5, 10, true},
                {10, 5, false},
                {5, 5, false},
                {-10, -5, true},
                {-5, -10, false}
        };
    }

    @Test(dataProvider = "isLessThanData", description = "Проверка метода isLessThan")
    public void testIsLessThan(int a, int b, boolean expected) {
        assertEquals(NumberComparator.isLessThan(a, b), expected, "Проверка " + a + " < " + b);
    }
}




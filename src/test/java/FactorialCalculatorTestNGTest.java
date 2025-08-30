import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FactorialCalculatorTestNGTest {

    // --- DataProvider для factorial ---
    @DataProvider(name = "factorialData")
    public Object[][] factorialData() {
        return new Object[][]{
                {0, 1L},
                {1, 1L},
                {2, 2L},
                {3, 6L},
                {5, 120L},
                {10, 3628800L},
                {20, 2432902008176640000L}
        };
    }

    @Test(dataProvider = "factorialData", description = "Проверка корректности вычисления факториала")
    public void testFactorialCorrectly(int n, long expected) {
        assertEquals(FactorialCalculator.factorial(n), expected, "Факториал числа " + n + " должен быть " + expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class, description = "Проверка исключения для отрицательного числа")
    public void testFactorialOfNegativeNumberThrowsException() {
        FactorialCalculator.factorial(-1);
    }
    }


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ArithmeticCalculatorTestNGTest {

    // --- DataProvider для add ---
    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][]{
                {1, 1, 2},
                {5, -3, 2},
                {-10, 20, 10},
                {0, 0, 0},
                {100, 200, 300}
        };
    }

    @Test(dataProvider = "addData", description = "Проверка корректности сложения")
    public void testAdd(int a, int b, int expected) {
        assertEquals(ArithmeticCalculator.add(a, b), expected, "Сложение " + a + " + " + b + " должно быть " + expected);
    }

    // --- DataProvider для subtract ---
    @DataProvider(name = "subtractData")
    public Object[][] subtractData() {
        return new Object[][]{
                {5, 2, 3},
                {10, -5, 15},
                {-7, -3, -4},
                {0, 0, 0},
                {200, 100, 100}
        };
    }

    @Test(dataProvider = "subtractData", description = "Проверка корректности вычитания")
    public void testSubtract(int a, int b, int expected) {
        assertEquals(ArithmeticCalculator.subtract(a, b), expected, "Вычитание " + a + " - " + b + " должно быть " + expected);
    }    // --- DataProvider для multiply ---
    @DataProvider(name = "multiplyData")
    public Object[][] multiplyData() {
        return new Object[][]{
                {2, 3, 6},
                {5, -2, -10},
                {-4, -3, 12},
                {0, 10, 0},
                {1, 1, 1},
                {10, 0, 0}
        };
    }

    @Test(dataProvider = "multiplyData", description = "Проверка корректности умножения")
    public void testMultiply(int a, int b, int expected) {
        assertEquals(ArithmeticCalculator.multiply(a, b), expected, "Умножение " + a + " * " + b + " должно быть " + expected);
    }

    // --- DataProvider для divide ---
    @DataProvider(name = "divideData")
    public Object[][] divideData() {
        return new Object[][]{
                {10, 2, 5.0},
                {7, 2, 3.5},
                {-10, 4, -2.5},
                {0, 5, 0.0}
        };
    }

    @Test(dataProvider = "divideData", description = "Проверка корректности деления")
    public void testDivide(int a, int b, double expected) {
        assertEquals(ArithmeticCalculator.divide(a, b), expected, 0.001, "Деление " + a + " / " + b + " должно быть " + expected);
    }

    @Test(expectedExceptions = ArithmeticException.class, description = "Проверка исключения при делении на ноль")
    public void testDivideByZeroThrowsException() {
        ArithmeticCalculator.divide(10, 0);
    }
}



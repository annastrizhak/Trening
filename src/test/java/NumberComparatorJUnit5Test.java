import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для NumberComparator (JUnit 5)")
public class NumberComparatorJUnit5Test {

    // --- Тесты для compare ---
    @ParameterizedTest(name = "Сравнение {0} и {1}: ожидаемый результат {2}")
    @CsvSource({
            "5, 5, 0",    // Равны
            "10, 5, 1",   // a > b (положительный результат)
            "5, 10, -1",  // a < b (отрицательный результат)
            "-5, -5, 0",
            "-10, 5, -1",
            "5, -10, 1"
    })
    @DisplayName("Метод compare должен возвращать корректный результат сравнения")
    void compareShouldReturnCorrectResult(int a, int b, int expectedSign) {
        int result = NumberComparator.compare(a, b);
        if (expectedSign == 0) {
            assertEquals(0, result);
        } else if (expectedSign > 0) {
            assertTrue(result > 0, "Ожидалось, что " + a + " > " + b);
        } else {
            assertTrue(result < 0, "Ожидалось, что " + a + " < " + b);
        }
    }

    // --- Тесты для areEqual ---
    @ParameterizedTest(name = "Числа {0} и {1} равны: {2}")
    @CsvSource({
            "5, 5, true",
            "10, 5, false",
            "-7, -7, true",
            "0, 1, false"
    })
    @DisplayName("Метод areEqual должен корректно проверять равенство чисел")
    void areEqualShouldReturnCorrectBoolean(int a, int b, boolean expected) {
        assertEquals(expected, NumberComparator.areEqual(a, b));
    }

    // --- Тесты для isGreaterThan ---
    @ParameterizedTest(name = "{0} > {1}: {2}")
    @CsvSource({
            "10, 5, true",
            "5, 10, false",
            "5, 5, false",
            "-5, -10, true",
            "-10, -5, false"
    })
    @DisplayName("Метод isGreaterThan должен корректно проверять, является ли первое число больше второго")
    void isGreaterThanShouldReturnCorrectBoolean(int a, int b, boolean expected) {
        assertEquals(expected, NumberComparator.isGreaterThan(a, b));
    }

    // --- Тесты для isLessThan ---
    @ParameterizedTest(name = "{0} < {1}: {2}")
    @CsvSource({
            "5, 10, true",
            "10, 5, false",
            "5, 5, false",
            "-10, -5, true",
            "-5, -10, false"
    })
    @DisplayName("Метод isLessThan должен корректно проверять, является ли первое число меньше второго")
    void isLessThanShouldReturnCorrectBoolean(int a, int b, boolean expected) {
        assertEquals(expected, NumberComparator.isLessThan(a, b));
    }
}



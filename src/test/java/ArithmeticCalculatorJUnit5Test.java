import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для ArithmeticCalculator (JUnit 5)")

public class ArithmeticCalculatorJUnit5Test {
    // --- Тесты для add ---
@ParameterizedTest(name = "{0} + {1} = {2}")
@CsvSource({
        "1, 1, 2",
        "5, -3, 2",
        "-10, 20, 10",
        "0, 0, 0",
        "100, 200, 300"
})

@DisplayName("Сложение должно работать корректно")
    void addShouldCalculateCorrectly(int a, int b, int expected){
    assertEquals(expected, ArithmeticCalculator.add(a,b));
}

// --- Тесты для subtract ---
@ParameterizedTest(name = "{0} - {1} = {2}")
@CsvSource({
            "5, 2, 3",
            "10, -5, 15",
            "-7, -3, -4",
            "0, 0, 0",
            "200, 100, 100"
    })

@DisplayName("Вычитание должно работать корректно")
    void subtractShouldCalculateCorrectly(int a, int b, int expected){
    assertEquals(expected, ArithmeticCalculator.subtract(a, b));
}

    // --- Тесты для multiply ---
    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({
            "2, 3, 6",
            "5, -2, -10",
            "-4, -3, 12",
            "0, 10, 0",
            "1, 1, 1",
            "10, 0, 0"
    })

@DisplayName("Умножение должно работать корректно")
    void multiplyShouldCalculateCorrectly(int a, int b, int expected){
    assertEquals(expected, ArithmeticCalculator.multiply(a, b));
    }

    // --- Тесты для divide ---
    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({
            "10, 2, 5.0",
            "7, 2, 3.5",
            "-10, 4, -2.5",
            "0, 5, 0.0"
    })

@DisplayName("Деление должно работать корректно")
    void divideShouldCalculateCorrectly(int a, int b, double expected){
    assertEquals(expected, ArithmeticCalculator.divide(a, b), 0.001);
    }

@Test
@DisplayName("Деление на ноль должно выбрасывать ArithmeticException")

     void divideByZeroShouldThrowException(){
    ArithmeticException thrown = assertThrows(
            ArithmeticException.class,
            () -> ArithmeticCalculator.divide(10, 0),
            "Ожидалось ArithmeticException при делении на ноль"
    );
    assertTrue(thrown.getMessage().contains("Деление на ноль"));
    }
}

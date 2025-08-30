import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для FactorialCalculator (JUnit 5)")

public class FactorialCalculatorJUnit5Test {
    @Test
    @DisplayName("Факториал 0 должен быть 1")

    void factorialOfZeroShouldBeOne() {
         assertEquals(1, FactorialCalculator.factorial(0));
    }

    @Test
    @DisplayName("Факториал 1 должен быть 1")

    void factorialOfOneShouldBeOne(){
        assertEquals(1, FactorialCalculator.factorial(1));
    }

    @ParameterizedTest(name = "Факториал {0} = {1}")
    @CsvSource({
            "3, 6",
            "2, 2",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })

    void factorialShouldCalculateCorrectly(int n, long expected){
        assertEquals(expected, FactorialCalculator.factorial(n));
    }

    @Test
    @DisplayName("Факториал отрицательного числа должен выбрасывать IllegalArgumentException")

    void factorialOfNegativeNumberShouldThrowException(){
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> FactorialCalculator.factorial(-1),
                "Ожидалось IllegalArgumentException для отрицательного числа"
        );
        assertTrue(thrown.getMessage().contains("неотрицательных чисел"));

        }
    }


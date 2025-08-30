import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для GeometryUtils (JUnit 5)")

public class GeometryUtilsJUnit5Test {

    // --- Тесты для calculateTriangleArea ---
    @ParameterizedTest(name = "Площадь треугольника с основанием {0} и высотой {1} = {2}")
    @CsvSource({
            "10, 5, 25.0",
            "4, 6, 12.0",
            "7.5, 2.0, 7.5",
            "1, 1, 0.5"
})

@DisplayName("Расчет площади треугольника должен быть корректным")

    void calculateTriangleAreaShouldReturnCorrectValue(double base, double height, double expectedArea) {
        assertEquals(expectedArea, GeometryUtils.calculateTriangleArea(base, height), 0.001);
    }

    @ParameterizedTest(name = "Отрицательное основание ({0}) или высота ({1}) должны выбрасывать исключение")
    @CsvSource({
            "-5, 10",
            "10, -5",
            "0, 10",
            "10, 0",
            "-1, -1"
    })
    @DisplayName("Передача неположительных значений должна выбрасывать IllegalArgumentException")

    void calculateTriangleAreaWithNonPositiveValuesShouldThrowException(double base, double height) {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> GeometryUtils.calculateTriangleArea(base, height),
                "Ожидалось IllegalArgumentException для неположительных значений"
        );
        assertTrue(thrown.getMessage().contains("положительными числами"));
    }
}

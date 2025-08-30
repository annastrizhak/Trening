import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class GeometryUtilsTestNGTest {

    // --- DataProvider для calculateTriangleArea ---
    @DataProvider(name = "triangleAreaData")
    public Object[][] triangleAreaData() {
        return new Object[][]{
                {10.0, 5.0, 25.0},
                {4.0, 6.0, 12.0},
                {7.5, 2.0, 7.5},
                {1.0, 1.0, 0.5}
        };
    }

    @Test(dataProvider = "triangleAreaData", description = "Проверка корректности расчета площади треугольника")
    public void testCalculateTriangleAreaCorrectly(double base, double height, double expectedArea) {
        assertEquals(GeometryUtils.calculateTriangleArea(base, height), expectedArea, 0.001,
                "Площадь треугольника с основанием " + base + " и высотой " + height + " должна быть " + expectedArea);
    }

    // --- DataProvider для некорректных данных ---
    @DataProvider(name = "invalidTriangleAreaData")
    public Object[][] invalidTriangleAreaData() {
        return new Object[][]{
                {-5.0, 10.0},
                {10.0, -5.0},
                {0.0, 10.0},
                {10.0, 0.0},
                {-1.0, -1.0}
        };
    }

    @Test(dataProvider = "invalidTriangleAreaData", expectedExceptions = IllegalArgumentException.class,
            description = "Проверка исключения для неположительных основания или высоты")
    public void testCalculateTriangleAreaWithNonPositiveValuesThrowsException(double base, double height) {
        GeometryUtils.calculateTriangleArea(base, height);
    }
}


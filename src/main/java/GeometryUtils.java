public class GeometryUtils {

    /**
     * Вычисляет площадь треугольника по основанию и высоте.
     *
     * @param base   Основание треугольника.
     * @param height Высота треугольника.
     * @return Площадь треугольника.
     * @throws IllegalArgumentException Если основание или высота неположительны.
     */
    public static double calculateTriangleArea(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Основание и высота должны быть положительными числами.");
        }
        return 0.5 * base * height;
    }
}



public class NumberComparator {

/**
 * Сравнивает два целых числа.
 *
 *
 * @param a Первое число.
 * @param b Второе число.
 * @return 0, если числа равны;
 *         положительное число, если a больше b;
 *         отрицательное число, если a меньше b.
 */
public static int compare(int a, int b) {
    return Integer.compare(a, b); // Используем встроенный метод для сравнения
}

    /**
     * Проверяет, равны ли два целых числа.
     * @param a Первое число.
     * @param b Второе число.
     * @return true, если числа равны, иначе false.
     */
    public static boolean areEqual(int a, int b) {
        return a == b;
    }

    /**
     * Проверяет, является ли первое число больше второго.
     * @param a Первое число.
     * @param b Второе число.
     * @return true, если a > b, иначе false.
     */
    public static boolean isGreaterThan(int a, int b) {
        return a > b;
    }

    /**
     * Проверяет, является ли первое число меньше второго.
     * @param a Первое число.
     * @param b Второе число.
     * @return true, если a < b, иначе false.
     */
    public static boolean isLessThan(int a, int b) {
        return a < b;
    }
}



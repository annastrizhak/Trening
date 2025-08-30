public class ArithmeticCalculator {

    /**
     * Выполняет сложение двух целых чисел.
     *
     * @param a Первое число.
     * @param b Второе число.
     * @return Сумма a и b.
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Выполняет вычитание двух целых чисел.
     *
     * @param a Первое число.
     * @param b Второе число.
     * @return Разность a и b.
     */
    public static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Выполняет умножение двух целых чисел.
     *
     * @param a Первое число.
     * @param b Второе число.
     * @return Произведение a и b.
     */
    public static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Выполняет деление двух целых чисел.
     *
     * @param a Делимое.
     * @param b Делитель.
     * @return Результат деления a на b (double для точности).
     * @throws ArithmeticException Если b равно 0.
     */
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        return (double) a / b;
    }
}


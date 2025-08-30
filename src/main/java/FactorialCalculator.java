public class FactorialCalculator {

    /**
     * Вычисляет факториал числа.
     *
     * @param n Неотрицательное целое число.
     * @return Факториал числа n.
     * @throws IllegalArgumentException Если n отрицательное или слишком велико для long.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал определен только для неотрицательных чисел.");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        // Максимальное n, для которого factorial(n) помещается в long, это 20.
        // 21! уже вызывает переполнение long.
        if (n > 20) {
            throw new IllegalArgumentException("Число " + n + " слишком велико для вычисления факториала без переполнения long.");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

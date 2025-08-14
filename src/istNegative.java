public class istNegative {
    public static boolean isNegative(int number) {
        if (number < 0) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println("Число 25 отрицательное? " + isNegative(25));
        System.out.println("Число 0 отрицательное? " + isNegative(0));
        System.out.println("Число -5 отрицательное? " + isNegative(-5));
    }
}

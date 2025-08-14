import java.util.Arrays;

public class checkSum {
    public static boolean checkSumRange (int a, int b) {
        int sum = a + b;
        if (sum >= 10 && sum <= 20) {
            return true;
        } else {
            return false;
        }
        }
public static void main(String[] args) {
    System.out.println("Сумма 9 и 5: " + checkSumRange(9, 5));
    System.out.println("Сумма 10 и 11: " + checkSumRange(10, 11));}
}

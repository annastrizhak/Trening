import java.util.Arrays;
public class ArrayFill {
    public static int[] createFillArray() {
        int[] lotsNumbers = new int[100];
        for (int i = 0; i < lotsNumbers.length; i++) {
            lotsNumbers[i] = i + 1;
        }
        return lotsNumbers;
    }
    public static void main(String[] args) {
        int[] fillArray = createFillArray();
        System.out.println("Заполненный массив");
        System.out.println(Arrays.toString(fillArray));
    }
}

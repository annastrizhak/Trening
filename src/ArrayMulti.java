import java.util.Arrays;
public class ArrayMulti {
    public static void multiplyNumbers(int[] arr) {
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] = arr[i] * 2;
            }
        }
        System.out.println("Измененный массив: " + Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[]numbers = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        multiplyNumbers(numbers);
    }
}

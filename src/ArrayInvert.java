import java. util.Arrays;
public class ArrayInvert {
    public static void invertArray(int[] arr) {
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        for (int i = 0; i < arr.length; i ++) {
            if (arr[i] == 0) {
                arr[i] = 1;
             }else {
                arr[i] = 0;
            }
        }
        System.out.println("Измененный массив: " + Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] binaryArray = { 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 };
        invertArray(binaryArray);
    }
}

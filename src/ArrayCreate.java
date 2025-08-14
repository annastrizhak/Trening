import java.util.Arrays;
public class ArrayCreate {
    public static int[] createLenArray(int len, int initialValue) {
        int[] newArray = new int[len];
        for (int i = 0; i < newArray.length; i++) {
            newArray[i] = initialValue;
        }
        return newArray;
    }
    public static void main(String[] args) {
        int[] arrayA = createLenArray(6,0);
        System.out.println("Массив длиной 6, заполнен 0: " + Arrays.toString(arrayA));
        System.out.println("*************");
        int[] arrayB = createLenArray(3,8);
        System.out.println("Массив длиной 3, заполнен 8: " + Arrays.toString(arrayB));
    }
}

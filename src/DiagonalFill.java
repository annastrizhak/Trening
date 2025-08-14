import java.util.Arrays;
public class DiagonalFill {
    public static int[][] fillDiagonal(int size) {
        int[][] matrix = new int[size][size];
        System.out.println("Исходный массив (заполнен нулями):");
        for (int i = 0; i < size; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
        System.out.println("----------");
        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
        }
        System.out.println("Диагональ заполнена единицами");
        for (int i = 0; i < size; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
        return matrix;
        }
        public static void main(String[] args) {
            System.out.println("Диагональ массива 3*3");
            fillDiagonal(3);
        }
}

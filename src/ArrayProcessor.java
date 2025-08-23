  // 1. Пользовательские исключения

  import java.util.Arrays;

  /**
   * Исключение при неверном размере массива
   */

  class MyArraySizeException extends RuntimeException {
      public MyArraySizeException(String message) {
          super(message);
      }
  }

  /**
  * Исключение при неверных данных в ячейке массива
   */

 class MyArrayDataException extends RuntimeException {
     public MyArrayDataException(String message, int row, int col) {
         super(message + " в ячейке [" + row + "][" + col + "]");
     }
  }

  public class ArrayProcessor {
     private static final int REQUIRED_SIZE = 4; // Требуемый размер массива

      /**
       * Обработка двухмерного строкового массива размером 4х4
       * Преобразование элементов в int и суммирование их.
       *
       * @param arr Входной двухмерный строковый массив.
       * @throws MyArraySizeException - если массив размером не 4х4.
       * @throws MyArrayDataException - если элемент массива не может быть преобразован в int
       */

      public static int processArray(String[][] arr) {
          // Проверка размера массива
          if (arr == null || arr.length != REQUIRED_SIZE) {
              throw new MyArraySizeException("Массив должен быть размером " + REQUIRED_SIZE +
                      " х " + REQUIRED_SIZE + ". Обнаружен неверный размер по строкам: " +
                      (arr == null || arr.length != REQUIRED_SIZE));
          }
          for (int i = 0; i < arr.length; i ++) {
              if (arr[i] == null || arr[i].length != REQUIRED_SIZE) {
                  throw new MyArraySizeException("Массив должен быть размером " + REQUIRED_SIZE +
                          " х " + REQUIRED_SIZE + ". Обнаружен неверный размер по столбцам в строке: " +
                          (arr[i] == null || arr[i].length != REQUIRED_SIZE));
              }
          }

          int totalSum = 0;

          //  Проход по элементам, преобразуем и суммируем

          for (int i = 0; i < REQUIRED_SIZE; i ++) {
              for (int j = 0; j < REQUIRED_SIZE; j ++) {
                  try {
                      totalSum += Integer.parseInt(arr[i][j]);
                  } catch (NumberFormatException e) {
                      throw new MyArrayDataException("Неверные данные: '" + arr[i][j] +
                              "' не является числом", i, j);
                  }
              }
              }
          return totalSum;
          }
public static void main(String[] args) {
    System.out.println("---Демонстрация метода processArray----" );

    // 1. Тестовый массив с правильными данными: 4х4 с числами

    String[][] validArray = {
            {"1", "2", "3", "4"},
            {"5", "6", "7", "8"},
            {"9", "10", "11", "12"},
            {"13", "14", "15", "16"}
    };

    // 2. Тестовый массив: 4х4 с неверными данными

    String[][] invalidDataArray = {
            {"1", "2", "3", "4"},
            {"5", "text", "7", "8"},
            {"9", "10", "11", "12"},
            {"13", "14", "15", "16"}
    };

    // 3. Тестовый массив: с неверным размером 4х3

    String[][] invalidSizeArray1 = {
            {"1", "2", "3", "4"},
            {"5", "6", "7", "8"},
            {"9", "10", "11", "12"},
    };

    // 4. Тестовый массив: с неверным размером 3х4

    String[][] invalidSizeArray2 = {
            {"1", "2", "3"},
            {"4", "5", "6"},
            {"7", "8", "9"},
            {"10", "11", "12"}
    };

    //  Тест 1. Корректный массив

    System.out.println("\n Попытка обработать корректный массив:");
          try {
              int sum = processArray(validArray);
              System.out.println("Сумма элементов корректного массива: " + sum);
          } catch (MyArraySizeException e) {
              System.err.println("Ошибка размера массива: " + e.getMessage());
          } catch (MyArrayDataException e) {
              System.err.println("Ошибка данных массива: " + e.getMessage());
          }

          //   Тест 2. Массив с некорректными данными

    System.out.println("\n Попытка обработать массив с неверными данными: ");
          try {
              int sum = processArray(invalidDataArray);
              System.out.println("Сумма элементов массива с неверными данными: " + sum);
          } catch (MyArraySizeException e) {
              System.err.println("Ошибка размера массива: " + e.getMessage());
          } catch (MyArrayDataException e) {
              System.err.println("Ошибка данных массива: " + e.getMessage());
          }

          // Тест 3. Массив: с неверным размером 4х3

    System.out.println("\n Попытка обработать массив с неверными размером 4х3: ");
          try {
              int sum = processArray(invalidSizeArray1);
              System.out.println("Сумма элементов массива неверного размера " + sum);
          } catch (MyArraySizeException e) {
              System.err.println("Ошибка размера массива: " + e.getMessage());
          } catch (MyArrayDataException e) {
              System.err.println("Ошибка данных массива: " + e.getMessage());
          }

           // Тест 3. Массив: с неверным размером 3х4

    System.out.println("\n Попытка обработать массив с неверными размером 3х4: ");
    try {
        int sum = processArray(invalidSizeArray2);
        System.out.println("Сумма элементов массива неверного размера " + sum);
    } catch (MyArraySizeException e) {
        System.err.println("Ошибка размера массива: " + e.getMessage());
    } catch (MyArrayDataException e) {
        System.err.println("Ошибка данных массива: " + e.getMessage());
    }

    System.out.println("\n ------Демонстрация ArrayIndexOutOfBoundsException ---");

       //  Генерация и поимка ArrayIndexOutOfBoundsException

    int[] numbers = { 10, 20, 30};
    System.out.println("Массив: [10, 20, 30]" );

    try {
        //  Доступ к элементу за пределами массива
        System.out.println("Попытка получить элемент по индексу 3");
        int value = numbers[3];
        System.out.println("Значение: " + value);
    } catch (ArrayIndexOutOfBoundsException e) {
        System.err.println("Поймано исключение: ArrayIndexOutOfBoundsException!");
        System.err.println("Сообщение: " + e.getMessage());
        System.err.println("Это происходит, когда вы пытаетесь получить доступ к индексу, " +
                "который находится за пределами допустимого диапазона массива (от 0 до length-1).");
            }
      }
  }
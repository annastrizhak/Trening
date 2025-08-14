public class StringPrint {
    public static void printStringMulti (String text, int count) {
        for (int i = 0; i < count; i ++) {
            System.out.println(text);
        }
        }
public static void main (String[] args) {
    System.out.println("Пример 1");
    printStringMulti("Привет, Андрей!",4 );
    System.out.println("******");

    System.out.println("Пример 2");
    printStringMulti("Проверка", 2);
}
}

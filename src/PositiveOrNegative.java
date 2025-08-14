public class PositiveOrNegative {
        public static void printPozitivNegativ (int number) {
       if (number >= 0) {
           System.out.println("Число " + number + " является положительным.");
       } else {
           System.out.println("Число " + number + " является отрицательным.");
       }
    }
    public static void main (String[] args) {
            printPozitivNegativ(10);
            printPozitivNegativ(0);
            printPozitivNegativ(-105);
    }
}

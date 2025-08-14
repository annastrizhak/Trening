public class LeapYear {
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == 0) {
            return true;
        }
        else if (year % 4 == 0) {
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println("Год 2024 високосный? " + isLeapYear(2024));
        System.out.println("Год 2025 високосный? " + isLeapYear(2025));
        System.out.println("Год 1600 високосный? " + isLeapYear(1600));
    }
}

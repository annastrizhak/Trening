import java.util.*;

// Класс телефонный справочник

class PhoneBook {
    // Используем Map, где ключ - фамилия (String), а значение - список телефонных номеров (List<String>)
    private Map<String, List<String>> phoneBook;

    public PhoneBook() {
        this.phoneBook = new HashMap<>();
            }

    /**
     * Добавляет запись в телефонный справочник.
     * Если фамилия уже существует, номер добавляется к существующему списку.
     * @param surname Фамилия.
     * @param phoneNumber Телефонный номер.
     */

    public void add(String surname, String phoneNumber) {
        // Проверяем, существует ли уже такая фамилия в справочнике
        List<String> numbers = phoneBook.getOrDefault(surname, new ArrayList<>());
        // Добавляем номер в список, если его там еще нет
        if (!numbers.contains(phoneNumber)) {
            numbers.add(phoneNumber);
            // Если список был создан заново - положить его в Map
        if (!phoneBook.containsKey(surname)) {
            phoneBook.put(surname, numbers);
            }
            System.out.println("Добавлена запись: " + surname + " -> " + phoneNumber);
        } else {
            System.out.println("Номер " + phoneNumber + " для фамилии " + surname + " уже существует.");
        }
    }

    /**
     * Ищет номер(а) телефона по фамилии.
     * @param surname Фамилия для поиска.
     * @return Список телефонных номеров для данной фамилии. Если фамилия не найдена, возвращает пустой список.
     */

    public List<String> get(String surname){
        List<String> numbers = phoneBook.get(surname);
        if (numbers == null || numbers.isEmpty()) {
            System.out.println("Фамилия '" + surname +"' не найдена в справочнике или у нее нет номеров.");
            return new ArrayList<>(); // если фамилия не найдена - возвращаем пустой список
        } else {
            return new ArrayList<>(numbers);
        }
    }

/**
 * Выводит весь справочник в консоль.
 */

public void printAll() {
    if (phoneBook.isEmpty()) {
        System.out.println("\nТелефонный справочник пуст.");
        return;
    }
    System.out.println("\n--- Полный телефонный справочник ---");
    // Сортируем по фамилии для более читаемого вывода
    phoneBook.keySet().stream().sorted().forEach(surname -> {
        System.out.println(surname + ": " + phoneBook.get(surname));
    });
    System.out.println("---------------------------------------");
}
}

public class PhoneBookApp {
    public static void main(String[] args) {
        PhoneBook myPhoneBook = new PhoneBook();

        System.out.println("--- Добавление записей ---");

        myPhoneBook.add("Иванов", "111-22-33");
        myPhoneBook.add("Петров", "444-55-66");
        myPhoneBook.add("Иванов", "777-88-99"); // Добавляем еще один номер для Иванова
        myPhoneBook.add("Сидоров", "000-11-22");
        myPhoneBook.add("Петров", "123-45-67"); // Еще один номер для Петрова
        myPhoneBook.add("Иванов", "111-22-33"); // Попытка добавить существующий номер

        myPhoneBook.printAll();

        System.out.println("\n--- Поиск номеров ---");
        // Поиск по существующей фамилии с несколькими номерами
        System.out.println("Номера для Иванова: " + myPhoneBook.get("Иванов"));

        // Поиск по существующей фамилии с одним номером
        System.out.println("Номера для Сидорова: " + myPhoneBook.get("Сидоров"));

        // Поиск по несуществующей фамилии
        System.out.println("Номера для Кузнецова: " + myPhoneBook.get("Кузнецов"));

        // Поиск по существующей фамилии с несколькими номерами
        System.out.println("Номера для Петрова: " + myPhoneBook.get("Петров"));

        // Демонстрация пустого справочника
        PhoneBook emptyPhoneBook = new PhoneBook();
        emptyPhoneBook.printAll();
    }
}

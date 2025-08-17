import java.time.LocalDate;

public class Product {

    // Поля класса - характеристики товара
    private String name;   // Название товара
    private LocalDate productionDate;    // Дата производства
    private String manufacturer;  // Производитель
    private String countryOfOrigin;  //  Страна происхождения
    private double price;  //Цена
    private boolean isBooked;  //   Наличие бронирования

    // Создаем конструктор

    public Product(String name, LocalDate productionDate, String manufacturer,
                   String countryOfOrigin, double price, boolean isBooked) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isBooked = isBooked;
    }

    //Для вывода информации о объекте на консоль

    public void displayInfoProduct() {
        System.out.println("---Информация о товаре---");
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price);
        System.out.println("Статус бронирования: " + (isBooked ? "Да" : "Нет"));
        System.out.println("-------------------------\n");
    }

    public static void main(String[] args) {
        Product water = new Product("Вода 'Горячий ключ'", LocalDate.of(2025, 8, 18),
                "Водовоз",
                "Россия",
                45.20,
                true
        );


        water.displayInfoProduct();
    }
}

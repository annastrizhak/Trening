import java.time.LocalDate;
import java.util.Arrays;

public class ProductA {
    private String name;  // Название
    private LocalDate productionDate; //Дата производства
    private String manufacturer;  // Производитель
    private String countryOfOrigin;   //Страна происхождения
    private double price; // Цена
    private boolean isBooked;   //Статус бронирования

    // Создаем конструктор

    public ProductA(String name, LocalDate productionDate, String manufacturer,
                    String countryOfOrigin, double price, boolean isBooked) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isBooked = isBooked;
    }

    //Вывод информации об объекте на консоль

    public void displayProductInfo() {
        System.out.println("------Информация о товаре-----");
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Статус бронирования: " + (isBooked ? "Да" : "Нет"));
        System.out.println("-------------------\n");
    }

    public static void main(String[] args) {

        // Объявляем массив объектов ProductA длиной 5

        ProductA[] productsArray = new ProductA [5];

        // Заполняем каждую ячейку массива новыми объектами ProductA

        productsArray[0] = new ProductA(
                "Samsung S25 Ultra",
                LocalDate.of(2025, 2, 1),
                "Samsung Corp.",
                "Korea",
                5599.99,
                true
        );
        productsArray[1] = new ProductA(
                "Ноутбук Asus ROG",
                LocalDate.of(2024, 3, 8),
                "ASUS",
                "Taiwan",
                3100.50,
                false
        );

        productsArray[2] = new ProductA(
                "Apple iPad Pro",
                LocalDate.of(2025, 3, 2),
                "Apple Inc.",
                "USA",
                1200.00,
                false
        );

        productsArray[3] = new ProductA(
                "Умные часы Xiaomi",
                LocalDate.of(2022, 6, 25),
                "Xiaomi Inc.",
                "China",
                4500.50,
                true
        );

        productsArray[4] = new ProductA(
                "Кофемашина DeLonghi",
                LocalDate.of(2024, 11, 3),
                "DeLonghi S.p.A.",
                "Italy",
                890.80,
                false
        );

        System.out.println("****Список всех товаров в массиве****");
        for (ProductA product : productsArray) {
            product.displayProductInfo();
        }
    }
}


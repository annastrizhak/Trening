import java.util.ArrayList;
import java.util.List;
public class Park {
    private String name; //   Название
    private String address;   //Адрес парка
    private List<Attraction> attractions;  // Список аттракционов в парке

    //   Создаем конструктор Park

    public Park(String name, String address) {
        this.name = name;
        this.address = address;
        this.attractions = new ArrayList<>();
    }

    //     Добавление нового аттракциона в парк

    public void addAttraction(String name, String workingHours, double cost) {
        Attraction newAttraction = new Attraction(name, workingHours, cost);
        this.attractions.add(newAttraction);
        System.out.println("Аттракцион '" + name + "' добавлен в парк '" + this.name + "'.");
    }

    //  Вывод информации обо всех аттракционах в парке

    public void displayAllAttraction() {
        System.out.println("----Информация о парке: " + name + " (" + address + " )");
        if (attractions.isEmpty()) {
            System.out.println("В этом парке нет аттракционов");
        } else {
            System.out.println("Доступные аттракционы: ");
            for (Attraction attraction : attractions) {
                attraction.displayAttractionInfo();
            }
        }
        System.out.println("------------------------\n");
    }

    // Внутренний класс Аттракцион

    private class Attraction {
        private String name;
        private String workingHours;
        private double cost;

        public Attraction(String name, String workingHours, double cost) {
            this.name = name;
            this.workingHours = workingHours;
            this.cost = cost;
        }


        //  Для вывода инфомации об атракционе

        public void displayAttractionInfo() {
            System.out.println("  Название аттракциона: " + name);
            System.out.println("  Время работы:  " + workingHours);
            System.out.println("  Стоимость: " + cost + " руб.");
            System.out.println("*************************");
        }
    }

    public static void main(String[] args) {

        // Создаем парк

        Park gorkogopark = new Park("Парк Горького", "ул. Большая Садовая, 14");

        // Добавляем аттракционы

        gorkogopark.addAttraction("Водные качели", "10:00 - 22:00", 450.00);
        gorkogopark.addAttraction("Комната страха", "10:00 - 22:00", 350.00);
        gorkogopark.addAttraction("Карусель 'Вихрь'", "10:00 - 22:00", 550.00);

        //   Выводим информацию о аттракционах в парке

        gorkogopark.displayAllAttraction();

        // Создаем пустой парк

        Park animepark = new Park("Аниме-парк", "ул. Профсоюзная,12");

        animepark.displayAllAttraction();
    }
}
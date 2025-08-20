import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

//   Создаем родительский класс

abstract class Animal {
    protected String name;   // Имя животного
    protected static int animalCount = 0; //  Общий счетчик всех животных

    public Animal(String name) {
        this.name = name;
        animalCount++;  // Увеличение счетчика при создании каждого животного
    }

    //  Методы, которые должны быть реализованы в дочерних классах

    public abstract void run(int distance);
    public abstract void swim(int distance);

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }
    }

    //  Класс Dog - наследуется от Animal

class Dog extends Animal {
    private static int dogCount = 0;  //  Счетчик собак

    //   Максимальные ограничения для собак

    private static final int MAX_RUN_DISTANCE = 500;
    private static final int MAX_SWIM_DISTANCE = 10;

    public Dog(String name){
        super(name);   //  Вызов конструктора родительского класса Animal
        dogCount++;  //   Увеличиваем счетчик собак
    }

  @Override

    public void run(int distance) {
        if (distance <= MAX_RUN_DISTANCE){
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name +" не может пробежать " + distance + " м. (Максимум: " + MAX_RUN_DISTANCE + " м.)");
                    }
  }

  @Override


    public void swim(int distance) {
        if (distance <= MAX_SWIM_DISTANCE) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name +" не может проплыть " + distance + " м. (Максимум: " + MAX_SWIM_DISTANCE + " м.)");
        }
    }

    public static int getDogCount(){
        return dogCount;
    }
}

   //  Создаем класс Cat - наследуется от Animal

class Cat extends Animal {
    private static int catCount = 0;  //  Счетчик котов

    //    Максимальные ограничения для кошек

    private static final int MAX_RUN_DISTANCE = 200;
    private static final int MAX_SWIM_DISTANCE = 0;

    private boolean satiety;  //  Сытость кота: false - голоден, true - сыт

    public Cat(String name) {
        super(name);  //  Вызов конструктора родительского класса Animal
        catCount++;  //  Увеличение счетчика котов
        this.satiety = false;  //  Кот изначально голоден
    }

    @Override

    public void run(int distance) {
        if (distance <= MAX_RUN_DISTANCE) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. (Максимум: " + MAX_RUN_DISTANCE + " м.)");
        }
    }

    @Override

    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    /**  Метод для кота, чтобы покушать с миски.
     * Еды хватает - кот и ест и становится сытым. Не хватает - кот не ест и будет голодным.
     * @param bowl  - миска для кота.
     * @param amount - количество еды, которое может съесть кот
     */

    public void eat(Bowl bowl, int amount) {
            if (satiety){
                System.out.println(name + ": Я уже сыт и не хочу есть.");
                return;
            }
            if (bowl.getFoodAmount() >= amount) {
                bowl.decreaseFood(amount); // Уменьшаем количество еды
                this.satiety = true;  // Кот становится сытым
                System.out.println(name + ": успешно покушал " + amount + " еды и теперь сыт.");
            } else {
                System.out.println(name + ": в миске недостаточно еды (" + bowl.getFoodAmount() + "/" + amount + "). Я не буду трогать.");
                   }
                }

                public boolean isSatiety(){
                  return satiety;
                }

                public static int getCatCount() {
                 return catCount;
                }
            }


    //  Создаем класс миски Bowl

    class Bowl {
        private int foodAmount;  // количество еды в миске

        public Bowl(int foodAmount) {
            if (foodAmount < 0) {
                System.out.println("Начальное количество еды не может быть отрицательным. Установлено 0");
                this.foodAmount = 0;
            } else {
                this.foodAmount = foodAmount;
            }
        }


        /** Уменьшает количество еды в миске.
         * @param amount Количество еды, которое нужно убрать.
         * @return true, если еды хватает и она уменьшена, false, если еды не хватает.
         */

        public boolean decreaseFood(int amount) {
            if (amount < 0) {
                System.out.println("Нельзя убирать отрицательное количество еды.");
                return false;
            }
            if (foodAmount >= amount){
                foodAmount -= amount;
                System.out.println("Из миски убрано " + amount + " еды. Остаток: " + foodAmount);
                return true;
            } else {
                System.out.println("В миске недостаточно еды для изъятия " + ". Текущее количество: " + foodAmount);
                return false;  // Еды не хватило.
            }
        }

        /** Добавляет количество еды в миску
         * @param amount Количество еды, которое нужно добавить.
         */

        public void addFood(int amount) {
            if (amount < 0) {
                System.out.println("Нельзя добавить отрицательное количество еды.");
                 return;
            }
            foodAmount += amount;
            System.out.println("В миску добавлено " + amount + " еды. Текущее количество: " + foodAmount);
                     }

        public int getFoodAmount() {
            return foodAmount;
        }

        public void displayFoodAmount(){
            System.out.println("В миске сейчас " + foodAmount + " еды.");
        }
    }


        public class AnimalShelter {
                    public static void main(String[] args) {
                        //  Животные и их действия
                        System.out.println("----Демонстрация животных----");
                        Dog dogTuzik = new Dog("Тузик");
                        Dog dogMaks = new Dog("Макс");
                        Cat catMurzik = new Cat("Мурзик");
                        Cat catBarsik = new Cat("Барсик");

                        dogMaks.run(150);
                        dogMaks.run(800);
                        dogMaks.swim(5);
                        dogMaks.swim(25);
                        System.out.println();

                        catMurzik.run(350);
                        catMurzik.run(20);
                        catMurzik.swim(1);  // Кот не умеет плавать
                        System.out.println();

                        //  Подсчет созданных животных
                        System.out.println("-----Создано животных: ------");
                        System.out.println("Всего животных создано: " + Animal.getAnimalCount());
                        System.out.println("Всего собак создано: " + Dog.getDogCount());
                        System.out.println("Всего кошек создано: " + Cat.getCatCount());
                        System.out.println();

                        //  Расширение для котов и миски

                        System.out.println("---Коты и Миски----" );

                        //  Создаем массив котов

                        Cat [] cats = new Cat[3];
                        cats [0] = new Cat("Рыжик");
                        cats[1] = new Cat("Чип");
                        cats[2] = new Cat("Дейл");

                         //  Создаем миску с едой

                        Bowl bowl = new Bowl(30);
                        bowl.displayFoodAmount();
                        System.out.println();

                        //   Зовем котов покушать

                        System.out.println("Коты пробуют кушать");
                        cats[0].eat(bowl, 10);  // Рыжик кушает 10
                        bowl.displayFoodAmount();  //  Проверяем остатки
                        cats[1].eat(bowl, 25);  //Чип пытается съесть 25, но в миске должно было оставаться 20
                        bowl.displayFoodAmount();  //  Проверяем остатки
                        cats[2].eat(bowl, 15);   //  Дейл кушает 15
                        bowl.displayFoodAmount();   //  Проверяем остатки


                        System.out.println("\n-----Результат сытости котов----");

                        for (Cat cat : cats) {
                            System.out.println(cat.getName() + " сыт " + (cat.isSatiety() ? "Да" : "Нет"));
                        }

                        System.out.println("----Добавление в миску еды---");
                        bowl.addFood(50); //  Добавляем еды -50 ед
                        bowl.displayFoodAmount();

                        System.out.println("\n ----Коты еще раз пробуют кушать после пополнения");
                        cats[1].eat(bowl, 25);
                        bowl.displayFoodAmount();
                        System.out.println("----Окончательный результат сытости котов--- ");
                        for (Cat cat : cats) {
                            System.out.println(cat.getName() + " сыт " + (cat.isSatiety() ? "Да" : "Нет"));
                            }

                        //  Проверяем общие счетчики еще раз

                        System.out.println("-----Окончательная статистика животных: ------");
                        System.out.println("Всего животных создано: " + Animal.getAnimalCount());
                        System.out.println("Всего собак создано: " + Dog.getDogCount());
                        System.out.println("Всего кошек создано: " + Cat.getCatCount());
                        }
                    }

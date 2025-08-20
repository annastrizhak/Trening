
// Enum для определения цвета
  enum Color {
      RED, BLUE, GREEN, YELLOW, BLACK, WHITE, ORANGE, PURPLE
  }

  //  Интерфейс Shape с абстрактными и дефолтным методами

interface Shape {
    /**
     * Возвращает площадь фигуры
     * @return Площадь фигуры
     */
    double getArea();

    /**
     * Возвращает периметр фигуры
     * @return Периметр фигуры
     */
    double getPerimeter();

    /**
     * Возвращает цвет заливки фигуры
     * @return Цвет заливки
     */
    Color getFullColor();

    /**
     * Возвращает цвет заливки границы
     * @return Цвет границы
     */
    Color getBorderColor();

    /**
     * Дефолтный метод
     * Вывод всех характеристик фигуры в консоль
     */
    default void printCharacteristics() {
        System.out.println("-------Фигура: " + this.getClass().getSimpleName() + "-------");
        System.out.println("Площадь: " + String.format("%.2f" , getArea()));
        System.out.println("Периметр: " + String.format("%.2f" , getPerimeter()));
        System.out.println("Цвет заливки: " +  getFullColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println("-----------------------------------------------\n");
    }
}

    // Класс круг
class Circle implements Shape {
      private double radius;
      private Color fullColor;
      private Color borderColor;

      public Circle(double radius, Color fullColor, Color borderColor) {
          if (radius <= 0) {
              throw new IllegalArgumentException("Радиус круга должен быть положительным.");
          }
          this.radius = radius;
          this.fullColor = fullColor;
          this.borderColor = borderColor;
      }

      @Override

       public double getArea() {
          return Math.PI * radius * radius;
      }

      @Override

        public double getPerimeter() {
          return 2 * Math.PI * radius;
      }

      @Override

        public Color getFullColor() {
          return fullColor;
                }

        @Override

        public Color getBorderColor() {
          return borderColor;
        }
            }

   //   Класс Прямоугольник

class Rectangle implements Shape {
      private double length;
      private double width;
      private Color fullColor;
      private Color borderColor;

 public Rectangle(double length, double width, Color fullColor, Color borderColor) {
     if (length <= 0 || width <= 0) {
         throw new IllegalArgumentException("Длина и ширина прямоугольника должны быть положительные.");
              }
     this.length = length;
     this.width = width;
     this.fullColor = fullColor;
     this.borderColor = borderColor;
 }
  @Override

    public double getArea(){
     return length * width;
  }

  @Override

  public double getPerimeter() {
     return 2 * (length + width);
  }

  @Override

    public Color getFullColor() {
     return fullColor;
  }

  @Override

    public Color getBorderColor() {
     return borderColor;
  }
}

   //  Класс треугольник

class Triangle implements Shape {
      private double sideA;
      private double sideB;
      private double sideC;
      private Color fullColor;
      private Color borderColor;

  public Triangle(double sideA, double sideB, double sideC, Color fullColor, Color borderColor) {
      if (sideA <= 0 || sideB <= 0 || sideC <= 0 ||!(sideA + sideB > sideC && sideB + sideC > sideA && sideA + sideC > sideB)) {
          throw new IllegalArgumentException("Неверные длины сторон для треугольника." +
                  "Все стороны должны быть положительными, и сумма любых двух сторон должна быть больше третьей.");
                }
      this.sideA = sideA;
      this.sideB = sideB;
      this.sideC = sideC;
      this.fullColor = fullColor;
      this.borderColor = borderColor;
        }

        @Override

    public double getArea() {
      //  Находим площадь треугольника по 3 сторонам
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
        }

        @Override

    public double getPerimeter() {
      return sideA + sideB + sideC;
        }

        @Override

        public Color getFullColor() {
            return fullColor;
        }

        @Override

        public Color getBorderColor() {
            return borderColor;
        }
}

public class ShapeCalculator {
      public static void main(String[] args) {
          System.out.println("Расчет характеристик геометрических фигур:\n");

          // Создаем различные фигуры необходимых форм

          Shape circle = new Circle(5.0, Color.RED, Color.GREEN);
          Shape rectangle = new Rectangle(4.0, 5.0, Color.BLACK, Color.BLUE);
          Shape triangle = new Triangle(4.0, 5.0, 6.0, Color.GREEN, Color.YELLOW);

          circle.printCharacteristics();
          rectangle.printCharacteristics();
          triangle.printCharacteristics();
                }
}

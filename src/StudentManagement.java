import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Objects;

   //   Класс Student

class Student {
    private String name;
    private String group;
    private int course;
    //  Оценки по предметам: ключ - название предмета, значение оценка (от 1 до 5)
    private Map<String, Integer> grades;

    public Student(String name, String group, int course, Map<String, Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new HashMap<>(grades);
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getCourse() {
        return course;
    }

    public Map<String, Integer> getGrades() {
        return new HashMap<>(grades);
    }

    // Расчет среднего балла
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Integer grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }

    // Перевод студента на следующий курс
    public void promoteToNextCourse() {
        this.course++;
        System.out.println(name + " переведен на " + this.course + " курс.");
    }


        @Override
        public int hashCode() {
            return Objects.hash(name, group, course);
        }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", group='" + group + '\'' +
                ", course=" + course +
                ", averageGrade=" + String.format("%.2f", getAverageGrade()) +
                '}';
    }

        }

    public class StudentManagement {
        /**
         * Удаляет студентов со средним баллом ниже 3 из коллекции.
         *
         * @param students Коллекция студентов.
         */
        public static void removeLowAchievers(Set<Student> students) {
            System.out.println("\n--- Удаление студентов со средним баллом < 3 ---");
            Iterator<Student> iterator = students.iterator();
            while (iterator.hasNext()) {
                Student student = iterator.next();
                if (student.getAverageGrade() < 3.0) {
                    System.out.println("Удален студент: " + student.getName() + " (средний балл: "
                            + String.format("%.2f", student.getAverageGrade()) + ")");
                    iterator.remove();
                }
            }
            System.out.println("Операция завершена.");
        }

        /**
         * Переводит студентов на следующий курс, если их средний балл >= 3.
         *
         * @param students Коллекция студентов.
         */

        public static void promoteStudents(Set<Student> students) {
            System.out.println("\n--- Перевод студентов на следующий курс ---");
            for (Student student : students) {
                if (student.getAverageGrade() >= 3.0) {
                    student.promoteToNextCourse();
                } else {
                    System.out.println(student.getName() + " остается на " + student.getCourse() +
                            " курсе (средний балл: " + String.format("%.2f", student.getAverageGrade()) + ")");
                }
            }
            System.out.println("Операция завершена.");
        }

        /**
         * Печатает на консоль имена студентов, обучающихся на заданном курсе.
         *
         * @param students Коллекция студентов.
         * @param course   Номер курса.
         */
        public static void printStudents(Set<Student> students, int course) {
            System.out.println("\n--- Студенты на " + course + " курсе ---");
            boolean found = false;
            for (Student student : students) {
                if (student.getCourse() == course) {
                    System.out.println("- " + student.getName());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("На " + course + " курсе нет студентов.");
            }
            System.out.println("------------------------------");
        }

        public static void main(String[] args) {
            // Создаем коллекцию студентов
            Set<Student> studentSet = new HashSet<>();
            // Создаем оценки для студентов
            Map<String, Integer> grades1 = new HashMap<>();
            grades1.put("Математика", 4);
            grades1.put("Физика", 5);
            grades1.put("Информатика", 4);

            Map<String, Integer> grades2 = new HashMap<>();
            grades2.put("Математика", 3);
            grades2.put("Химия", 2); // Средний балл < 3
            grades2.put("Биология", 3);

            Map<String, Integer> grades3 = new HashMap<>();
            grades3.put("История", 5);
            grades3.put("Литература", 5);

            Map<String, Integer> grades4 = new HashMap<>();
            grades4.put("Экономика", 2); // Средний балл < 3
            grades4.put("Право", 2);

            Map<String, Integer> grades5 = new HashMap<>();
            grades5.put("Математика", 5);
            grades5.put("Физика", 5);
            grades5.put("Информатика", 5);

            // Добавляем студентов

            studentSet.add(new Student("Иванова", "Гр101", 1, grades1));
            studentSet.add(new Student("Петров", "Гр102", 1, grades2));
            studentSet.add(new Student("Сидоров", "Гр201", 2, grades3));
            studentSet.add(new Student("Козлова", "Гр101", 1, grades4));
            studentSet.add(new Student("Смирнов", "Гр201", 2, grades5));
            studentSet.add(new Student("Пупкин", "Гр103", 1, Map.of("Английский", 3, "Немецкий", 3)));

            System.out.println("--- Изначальный список студентов ---");
            studentSet.forEach(System.out::println);

            // Печатаем студентов 1 курса
            printStudents(studentSet, 1);
            printStudents(studentSet, 2);
            printStudents(studentSet, 3); // Пока нет студентов на 3 курсе

            // Удаляем неуспевающих студентов
            removeLowAchievers(studentSet);
            System.out.println("\n--- Список студентов после удаления неуспевающих ---");
            studentSet.forEach(System.out::println);

            // Переводим студентов на следующий курс
            promoteStudents(studentSet);
            System.out.println("\n--- Список студентов после перевода на следующий курс ---");
            studentSet.forEach(System.out::println);

            // Печатаем студентов на разных курсах после изменений
            printStudents(studentSet, 1);
            printStudents(studentSet, 2);
            printStudents(studentSet, 3);
        }
    }




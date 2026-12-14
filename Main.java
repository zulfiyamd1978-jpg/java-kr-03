import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        catalog.add(new Course("CS101", "Основы Java", "Иванов И.И.", 5, 120));
        catalog.add(new Course("CS102", "Алгоритмы и структуры данных", "Иванов И.И.", 6, 95));
        catalog.add(new Course("CS201", "Базы данных", "Петров П.П.", 5, 80));
        catalog.add(new Course("CS205", "Общая алгебра", "Иванов И.И.", 4, 150));
        catalog.add(new Course("MA101", "Основы основ", "Сидорова А.В.", 4, 200));
        catalog.add(new Course("EN101", "Технология", "Смирнова Е.Н.", 2, 60));

        System.out.println("Все курсы:");
        List<Course> all = catalog.getAll();
        for (Course c : all) {
            System.out.println(c);
        }

        all.clear();
        System.out.println("\nРазмер каталога после очистки копии: " + catalog.getAll().size());

        System.out.println("\nПоиск по коду:");
        System.out.println("CS201 -> " + catalog.findByCode("CS201"));
        System.out.println("123 -> " + catalog.findByCode("123"));

        System.out.println("\nКурсы Иванова И.И. по убыванию студентов:");
        System.out.println(catalog.titlesByTeacher("Иванов И.И."));

        System.out.println("\nГруппировка по кредитам:");
        for (var entry : catalog.groupByCredits().entrySet()) {
            System.out.println("Кредитов " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nУдаление EN101:");
        System.out.println("Первый раз: " + catalog.remove("EN101"));
        System.out.println("Второй раз: " + catalog.remove("EN101"));

        System.out.println("\nПроверка исключений:");
        try {
            new Course("BAD01", "Тест", "Преподаватель", 15, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            catalog.add(new Course("CS101", "Другой курс", "Другой препод", 3, 50));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка дубликата: " + e.getMessage());
        }
    }
}


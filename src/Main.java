
public class Main {
    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        Course c1 = new Course("C01", "Java", "Иванов", 5, 30);
        Course c2 = new Course("C02", "Python", "Петров", 4, 25);
        Course c3 = new Course("C03", "Базы данных", "Иванов", 3, 40);
        Course c4 = new Course("C04", "Алгоритмы", "Петров", 5, 20);
        Course c5 = new Course("C05", "Математика", "Сидоров", 6, 35);
        Course c6 = new Course("C06", "Веб-разработка", "Иванов", 4, 15);

        catalog.add(c1);
        catalog.add(c2);
        catalog.add(c3);
        catalog.add(c4);
        catalog.add(c5);
        catalog.add(c6);

        System.out.println("Все курсы:");
        System.out.println(catalog.getAll());

        System.out.println("\nПоиск курса C01:");
        System.out.println(catalog.findByCode("C01"));

        System.out.println("\nУдаление курса C06:");
        System.out.println(catalog.remove("C06"));

        System.out.println("\nКурсы после удаления:");
        System.out.println(catalog.getAll());

        System.out.println("\nКурсы преподавателя Иванов:");
        System.out.println(catalog.titlesByTeacher("Иванов"));

        System.out.println("\nГруппировка по кредитам:");
        System.out.println(catalog.groupByCredits());

        try {
            Course wrong = new Course("C07", "", "Иванов", 5, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка создания курса: " + e.getMessage());
        }

        try {
            Course duplicate = new Course("C01", "Новый курс", "Сидоров", 3, 10);
            catalog.add(duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка добавления: " + e.getMessage());
        }
    }
}

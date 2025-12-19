public class Main {
    public static void main(String[] args) {

        System.out.println("Добро пожаловать в библиотеку!");
        System.out.println("===Система управления библиотекой===");

        Library library = new Library(10);

        Book book1 = new Book("B001", "Java для начинающих", "Иван Иванов", 350);
        Book book2 = new Book("B002", "Паттерны проектирования", "Петр Петров", 500);
        Magazine magazine1 = new Magazine("M001", "Computer World", 42, "2024-01-15");

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(magazine1);

        System.out.println("\nФорматированная информация:");
        System.out.println(LibraryUtils.formatItemInfo(book1));

        System.out.println("\nПроверка ID:");
        System.out.println("ID 'B001' валиден? " + LibraryUtils.isValidId("B001"));
        System.out.println("ID 'AB' валиден? " + LibraryUtils.isValidId("AB"));

        library.displayAllItems();

        // Показываем все материалы
        library.displayAllItems();

        System.out.println("\n=== Работа с материалами ===");
        book1.borrowItem();      // выдаём книгу
        book1.borrowItem();      // пытаемся выдать ещё раз
        magazine1.borrowItem();  // выдаём журнал

        // Показываем только доступные
        library.displayAvailableItems();

        System.out.println("\nВозвращаем книгу:");
        book1.returnItem();

        // Ищем материал по ID
        System.out.println("\n Поиск по ID 'B002':");
        LibraryItem found = library.findItemById("B002");
        if (found != null) {
            found.displayInfo();
        } else {
            System.out.print("Материал не найден");
        }

        System.out.println("\n=== Статистика ===");
        System.out.println("Всего библиотек создано: " + Library.getTotalLibraries());



        /*CoursePlatform platform = new CoursePlatform(5);

        platform.addCourse(new ProgrammingCourse("P001", "Java для начинающих", 499.99, "Java", "Начальный"));
        platform.addCourse(new ProgrammingCourse("P002", "Продвинутый Python", 799.50, "Python", "Продвинутый"));
        platform.addCourse(new DesignCourse("D001", "Основы Figma", 399.00, "Figma", true));

        platform.findCourseById("P001").activate();
        platform.findCourseById("D001").activate();

        platform.displayActiveCourses();

        platform.displayAllCourses();
        System.out.println("Выручка от активных курсов: " + CourseUtils.formatPrice(platform.getTotalRevenue()));

        System.out.println("\n=== Тест утилит ===");
        System.out.println(CourseUtils.formatPrice(123.4)); // → "123.40 руб."
        System.out.println("B001 валиден: " + CourseUtils.validateCourseId("B001")); // true
        System.out.println("b001 валиден: " + CourseUtils.validateCourseId("b001")); // fals

        System.out.println("=== Конец работы ===");*/





    }
}
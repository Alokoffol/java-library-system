package one;

public class Course {

    protected String courseId;
    protected String title;
    protected double price;
    protected boolean isActive;

    public Course(String courseId, String title, double price) {
        this.courseId = courseId;
        this.title = title;
        this.price = price;
        this.isActive = false; // по умолчанию неактивен
    }

    public String getCourseId() {return courseId;}
    public String getTitle() {return title;}
    public double getPrice() {return price;}
    public boolean isActive() {return isActive;}

    public void activate() {
        if (isActive) {
            System.out.println("Курс уже активен.");
        } else {
            isActive = true;
            System.out.println("Курс активирован.");
        }
    }

    public void deactivate() {
        if (!isActive) {
            System.out.println("Курс уже неактивен.");
        } else {
            isActive = false;
            System.out.println("Курс деактивирован.");
        }
    }

    public void displayInfo() {
        System.out.println("Идентификатор: " + courseId);
        System.out.println("Название: " + title);
        System.out.println("Цена: " + price);
        System.out.println("Доступно: " + (isActive ? "Да" : "Нет"));
    }

}

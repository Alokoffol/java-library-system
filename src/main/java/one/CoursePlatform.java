package one;

public class CoursePlatform {
    private Course[] courses;
    private int courseCount;
    private static int totalPlatforms; // ← исправлено имя

    public CoursePlatform(int lengthCourse) {
        courses = new Course[lengthCourse];
        courseCount = 0;
        totalPlatforms++; // ← увеличиваем, а не обнуляем!
    }

    public static int getTotalPlatforms() {
        return totalPlatforms;
    }

    public void addCourse(Course course) {
        if (courseCount < courses.length) {
            courses[courseCount] = course;
            courseCount++;
            System.out.println("Курс добавлен");
        } else {
            System.out.println("Больше курсов не добавить");
        }
    }

    public Course findCourseById(String id) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equals(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public void displayActiveCourses() {
        boolean found = false;
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].isActive()) {
                courses[i].displayInfo();
                System.out.println("------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нет активных курсов.");
        }
    }

    public double getTotalRevenue() {
        double sumPrice = 0.0;
        boolean hasActive = false;
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].isActive()) {
                sumPrice += courses[i].getPrice();
                hasActive = true;
            }
        }
        if (!hasActive) {
            System.out.println("Нет активных курсов.");
        }
        return sumPrice;
    }

    public void displayAllCourses() {
        if (courseCount == 0) {
            System.out.println("Нет курсов.");
            return;
        }
        for (int i = 0; i < courseCount; i++) {
            courses[i].displayInfo();
            System.out.println("------------------");
        }
    }

    public double getTotalAllCoursesRevenue() {
        double sum = 0.0;
        for (int i = 0; i < courseCount; i++) {
            sum += courses[i].getPrice();
        }
        return sum;
    }
}
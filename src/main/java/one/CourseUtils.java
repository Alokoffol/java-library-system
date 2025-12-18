package one;

public class CourseUtils {

    private CourseUtils() {}

    public static String formatPrice(double price) {
        return String.format("%.2f руб.", price);
    }


    public static boolean validateCourseId(String id) {
        if (id == null) {
            return false;
        }
        return id.matches("[A-Z]\\d{3}");
    }

}

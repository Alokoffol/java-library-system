public class LibraryUtils {

    private LibraryUtils() {}

    public static String formatItemInfo(LibraryItem item) {
        return item.getTitle() + " (ID: " + item.getId() + ")";
    }

    public static boolean isValidId(String id) {
        return id != null && id.length() >= 3;
    }

}

public class Library {

    private LibraryItem[] items;
    private int itemCount;

    private static int totalLibraries;

    public Library(int capacity) {
        items = new LibraryItem[capacity];
        itemCount = 0;
        totalLibraries = 0;
    }

    public static int getTotalLibraries() {return totalLibraries;}

    public void addItem(LibraryItem item) {
        if(itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
            System.out.println("Добавлено: " + item.getTitle());
        } else {
            System.out.println("Библиотека переполнена");
        }
    }

    public LibraryItem findItemById(String id) {
        for (int i = 0; i < items.length; i++) {
            if(items[i].getId().equals(id));
            return items[i];
        }
        return null;
    }

    public void displayAvailableItems() {
        System.out.println("\n=== Все материалы(" + itemCount + ")===");
        for (int i = 0; i < itemCount; i++) {
            if (items[i].isAvailable()) {
                items[i].displayInfo();
                System.out.println("---");
            }
        }
    }

    // Вывод всех items
    public void displayAllItems() {
        System.out.println("\n=== Все материалы (" + itemCount + ") ===");
        for (int i = 0; i < itemCount; i++) {
            items[i].displayInfo();
            System.out.println("---");
        }
    }

    public int countAvailableItems() {
        int count = 0;
        for (int i = 0; i < itemCount; i++) {
            if (items[i].isAvailable()) count++;
        }
        return count;
    }


}

public class Book extends LibraryItem {

    private String author;
    private int pages;

    public Book(String id, String title, String author, int pages) {
        super(id, title);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();  // вызываем родительский метод
        System.out.println("Автор: " + author);
        System.out.println("Страниц: " + pages);
    }

}

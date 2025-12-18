public class LibraryItem {

    protected String id;
    protected String title;
    protected boolean isAvailable;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

    public String getId() {return id;}
    public String getTitle() {return title;}
    public boolean isAvailable() {return isAvailable;}

    public void borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Книга выдана");
        } else {
            System.out.println("Книга была уже выдана");
        }
    }

    public void returnItem() {
        isAvailable = true;
        System.out.println("Книга возвращена");
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Название: " + title);
        System.out.println("Доступно: " + (isAvailable ? "Да" : "Нет"));
    }







}

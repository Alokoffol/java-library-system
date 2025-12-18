package one;

public class DesignCourse extends Course {
    private String softwareUsed;
    private boolean hasCertificate;

    public DesignCourse(String courseId, String title, double price, String softwareUsed, boolean hasCertificate) {
        super(courseId, title, price);
        this.softwareUsed = softwareUsed;
        this.hasCertificate = hasCertificate;
    }

    public String getSoftwareUsed() {
        return softwareUsed;
    }

    // Рекомендуемый вариант:
    public boolean hasCertificate() {
        return hasCertificate;
    }

    // Или, если хочешь строго по шаблону:
    // public boolean getHasCertificate() { return hasCertificate; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Используемое ПО: " + softwareUsed);
        System.out.println("Наличие сертификата: " + (hasCertificate ? "Да" : "Нет"));
    }
}
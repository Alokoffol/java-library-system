package one;

public class ProgrammingCourse extends Course {
    private String programmingLanguage;
    private String difficultyLevel;

    public ProgrammingCourse(String courseId, String title, double price, String programmingLanguage, String difficultyLevel) {
        super(courseId, title, price); // родитель сам установит isActive = false (если так в его конструкторе)
        this.programmingLanguage = programmingLanguage;
        this.difficultyLevel = difficultyLevel;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Язык программирования: " + programmingLanguage);
        System.out.println("Уровень сложности: " + difficultyLevel);
    }
}
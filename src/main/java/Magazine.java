class Magazine extends LibraryItem {

    private int issueNumber;
    private String publicationDate;

    public Magazine(String id, String title, int issueNumber, String publicationDate) {
        super(id, title);
        this.issueNumber = issueNumber;
        this.publicationDate = publicationDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Номер выпуска: " + issueNumber);
        System.out.println("Дата выпуска: " + publicationDate);
    }

}

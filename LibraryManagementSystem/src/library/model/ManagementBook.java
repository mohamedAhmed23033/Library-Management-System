package library.model;

public class ManagementBook extends Book {

    public ManagementBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getCategory() {
        return "Management";
    }

    @Override
    public int getBorrowDaysLimit() {
        return 10;
    }
}

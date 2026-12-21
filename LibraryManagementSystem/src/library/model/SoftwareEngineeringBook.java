package library.model;

public class SoftwareEngineeringBook extends Book {

    public SoftwareEngineeringBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getCategory() {
        return "Software Engineering";
    }

    @Override
    public int getBorrowDaysLimit() {
        return 14;
    }
}

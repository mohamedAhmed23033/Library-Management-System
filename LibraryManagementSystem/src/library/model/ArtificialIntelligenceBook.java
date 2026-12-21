package library.model;

public class ArtificialIntelligenceBook extends Book {

    public ArtificialIntelligenceBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getCategory() {
        return "Artificial Intelligence";
    }

    @Override
    public int getBorrowDaysLimit() {
        return 7;
    }
}

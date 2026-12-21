package library.model;

/**
 * Base abstract class for books created by BookFactory.
 */
public abstract class Book {

    private final String id;
    private final String title;
    private final String author;
    private boolean available;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getCategory();

    public abstract int getBorrowDaysLimit();

    @Override
    public String toString() {
        String status = available ? "Available" : "Borrowed";
        return String.format("[%s] %s by %s (%s) - %s", id, title, author, getCategory(), status);
    }
}

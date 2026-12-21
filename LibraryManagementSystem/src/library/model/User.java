package library.model;

public abstract class User {

    private final String id;
    private final String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract String getRole();

    public abstract int getMaxBorrowedBooks();

    @Override
    public String toString() {
        return String.format("%s (%s) - Role: %s", name, id, getRole());
    }
}

package library.model;

public class RegularUser extends User {

    public RegularUser(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Regular User";
    }

    @Override
    public int getMaxBorrowedBooks() {
        return 3;
    }
}

package library.model;

public class AdminUser extends User {

    public AdminUser(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public int getMaxBorrowedBooks() {
        return 10;
    }
}

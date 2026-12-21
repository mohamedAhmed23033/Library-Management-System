package library.proxy;

import java.util.List;
import library.logger.Logger;
import library.model.Book;
import library.model.User;

/**
 * Pattern 4/5 - Proxy Pattern (RealSubject):
 * Builds the full library audit report.
 */
public class RealLibraryReport implements LibraryReport {

    private final List<Book> books;
    private final List<User> users;

    public RealLibraryReport(List<Book> books, List<User> users) {
        this.books = books;
        this.users = users;
        Logger.getInstance().log("RealLibraryReport: Generating full library report...");
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== CONFIDENTIAL ADMIN LIBRARY REPORT ===\n");
        sb.append("Total Books: ").append(books.size()).append("\n");
        sb.append("Total Registered Users: ").append(users.size()).append("\n");
        for (Book b : books) {
            sb.append("  * ").append(b.toString()).append("\n");
        }
        return sb.toString();
    }
}

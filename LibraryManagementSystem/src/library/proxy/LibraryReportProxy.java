package library.proxy;

import java.util.List;
import library.logger.Logger;
import library.model.Book;
import library.model.User;

/**
 * Pattern 4/5 - Proxy Pattern (Protection & Caching Proxy):
 * Checks Admin role, lazy-loads RealLibraryReport, and caches the generated report.
 */
public class LibraryReportProxy implements LibraryReport {

    private final User requester;
    private final List<Book> books;
    private final List<User> users;
    private RealLibraryReport realReport;
    private String cachedReport;

    public LibraryReportProxy(User requester, List<Book> books, List<User> users) {
        this.requester = requester;
        this.books = books;
        this.users = users;
    }

    public void invalidateCache() {
        this.cachedReport = null;
    }

    @Override
    public String generateReport() {
        if (requester == null || !"Admin".equalsIgnoreCase(requester.getRole())) {
            Logger.getInstance().log("Proxy Access Denied: Non-admin attempted to view report.");
            return "ACCESS DENIED: Only Admin users can generate confidential library reports.";
        }
        if (cachedReport == null) {
            if (realReport == null) {
                realReport = new RealLibraryReport(books, users);
            }
            cachedReport = realReport.generateReport();
        } else {
            Logger.getInstance().log("LibraryReportProxy: Returning cached report.");
        }
        return cachedReport;
    }
}

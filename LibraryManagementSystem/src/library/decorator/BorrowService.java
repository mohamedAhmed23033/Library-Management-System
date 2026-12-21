package library.decorator;

import library.model.Book;

/**
 * Pattern 3/5 - Decorator Pattern (Component Interface):
 * Common contract for base borrowing and optional add-on decorators.
 */
public interface BorrowService {

    double calculateFee(Book book);

    int getTotalBorrowDays(Book book);

    String getDescription(Book book);
}

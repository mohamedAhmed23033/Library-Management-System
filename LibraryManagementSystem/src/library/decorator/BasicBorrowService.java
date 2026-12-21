package library.decorator;

import library.model.Book;

/**
 * Pattern 3/5 - Decorator Pattern (ConcreteComponent):
 * Base borrowing service with standard days and zero add-on fee.
 */
public class BasicBorrowService implements BorrowService {

    @Override
    public double calculateFee(Book book) {
        return 0.0;
    }

    @Override
    public int getTotalBorrowDays(Book book) {
        return book.getBorrowDaysLimit();
    }

    @Override
    public String getDescription(Book book) {
        return "Standard Borrow (" + book.getTitle() + ")";
    }
}

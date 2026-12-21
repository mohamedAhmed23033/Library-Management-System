package library.decorator;

import library.model.Book;

/**
 * Pattern 3/5 - Decorator Pattern (ConcreteDecorator):
 * Adds +7 borrow days and +$10.0 add-on fee.
 */
public class ExtendedPeriodDecorator extends BorrowDecorator {

    public ExtendedPeriodDecorator(BorrowService wrappedService) {
        super(wrappedService);
    }

    @Override
    public double calculateFee(Book book) {
        return wrappedService.calculateFee(book) + 10.0;
    }

    @Override
    public int getTotalBorrowDays(Book book) {
        return wrappedService.getTotalBorrowDays(book) + 7;
    }

    @Override
    public String getDescription(Book book) {
        return wrappedService.getDescription(book) + " + Extended Period (+7 days)";
    }
}

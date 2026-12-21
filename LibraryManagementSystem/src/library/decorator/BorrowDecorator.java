package library.decorator;

import library.model.Book;

/**
 * Pattern 3/5 - Decorator Pattern (Abstract Decorator):
 * Wraps a BorrowService and forwards calls to the wrapped component.
 */
public abstract class BorrowDecorator implements BorrowService {

    protected final BorrowService wrappedService;

    public BorrowDecorator(BorrowService wrappedService) {
        this.wrappedService = wrappedService;
    }

    @Override
    public double calculateFee(Book book) {
        return wrappedService.calculateFee(book);
    }

    @Override
    public int getTotalBorrowDays(Book book) {
        return wrappedService.getTotalBorrowDays(book);
    }

    @Override
    public String getDescription(Book book) {
        return wrappedService.getDescription(book);
    }
}

package library.decorator;

import library.model.Book;

/**
 * Pattern 3/5 - Decorator Pattern (ConcreteDecorator):
 * Adds protective cover wrap and +$5.0 add-on fee.
 */
public class GiftWrapDecorator extends BorrowDecorator {

    public GiftWrapDecorator(BorrowService wrappedService) {
        super(wrappedService);
    }

    @Override
    public double calculateFee(Book book) {
        return wrappedService.calculateFee(book) + 5.0;
    }

    @Override
    public String getDescription(Book book) {
        return wrappedService.getDescription(book) + " + Protective Cover";
    }
}

public class BestsellerBookDecorator extends AbstractBookDecorator {

    public BestsellerBookDecorator(Book book) {
        super(book);
        book.setBestseller(true); // mark the book as bestseller
    }

    @Override
    public String getDescription() {
        return book.getDescription() + " [Bestseller]";
    }

    @Override
    public double getPrice() {
        return book.getPrice() * 1.2; // optional: 20% markup for bestseller
    }
}

package lab5;

public class BorrowingService implements BorrowingServiceAPI {

    private static final BorrowingService instance =
            new BorrowingService();

    private int borrowingLimit;

    private BorrowingService() {
        borrowingLimit = 3;
    }

    // Part 7: Singleton implementation
    public static BorrowingService getInstance() {
        return instance;
    }

    @Override
    public BorrowingBookResult borrowBook(Member member, Book book) {

        if (member == null || book == null)
            return new BorrowingBookResult(false,
                    "Member or book is null.");

        if (member.getBorrowedBooks().contains(book))
            return new BorrowingBookResult(false,
                    "Book already borrowed by this member.");

        if (!book.getIsAvailable())
            return new BorrowingBookResult(false,
                    "Book is unavailable.");

        if (member.borrowedBooksCount() >= borrowingLimit)
            return new BorrowingBookResult(false,
                    "Borrowing limit of 3 reached.");

        member.getBorrowedBooks().add(book);
        book.setIsAvailable(false);

        return new BorrowingBookResult(true,
                "Book borrowed successfully.");
    }

    @Override
    public BorrowingBookResult returnBook(Member member, Book book) {

        if (member == null || book == null)
            return new BorrowingBookResult(false,
                    "Member or book is null.");

        if (!member.getBorrowedBooks().contains(book))
            return new BorrowingBookResult(false,
                    "Member has not borrowed this book.");

        member.getBorrowedBooks().remove(book);
        book.setIsAvailable(true);

        return new BorrowingBookResult(true,
                "Book returned successfully.");
    }
}

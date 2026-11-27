package lab5;

public class BorrowingService implements BorrowingServiceAPI {

    private static final int BORROWING_LIMIT = 3;

    @Override
    public BorrowingBookResult borrowBook(Member member, Book book) {

        if (member == null || book == null) {
            return new BorrowingBookResult(false,
                    "Invalid member or book.");
        }

        if (member.getBorrowedBooks().contains(book)) {
            return new BorrowingBookResult(false,
                    "You have already borrowed this book.");
        }

        if (!book.getIsAvailable()) {
            return new BorrowingBookResult(false,
                    "Book is currently unavailable.");
        }

        if (member.borrowedBooksCount() >= BORROWING_LIMIT) {
            return new BorrowingBookResult(false,
                    "Borrowing limit of 3 books reached.");
        }

        member.getBorrowedBooks().add(book);
        book.setIsAvailable(false);

        return new BorrowingBookResult(true,
                "Book borrowed successfully.");
    }

    @Override
    public BorrowingBookResult returnBook(Member member, Book book) {

        if (member == null || book == null) {
            return new BorrowingBookResult(false,
                    "Invalid member or book.");
        }

        if (!member.getBorrowedBooks().contains(book)) {
            return new BorrowingBookResult(false,
                    "You have not borrowed this book or it has already been returned.");
        }

        member.getBorrowedBooks().remove(book);
        book.setIsAvailable(true);

        return new BorrowingBookResult(true,
                "Book returned successfully.");
    }
}
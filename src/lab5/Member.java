
package lab5;

import java.util.ArrayList;
import java.util.Iterator;

public class Member {

    private String name;
    // changed PaperBook to Book
    private ArrayList<Book> borrowedBooks; // Book class dependency
    private BorrowingService borrowingService; // Singleton service

 // Original constructor for existing tests
    public Member(String name) {
        this(name, BorrowingService.getInstance());
    }

    // Part 7: Constructor injection
    public Member(String name, BorrowingService service) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingService = service;
    }

    public String getName() {
        return name;
    }

    // changed PaperBook to Book
    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Part 7: Return the injected BorrowingService
    public BorrowingService getBorrowingService() {
        return borrowingService;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Member: " + name;
    }

    // changed PaperBook to Book
    public void borrowBook(Book book) {
        // Part 7: Delegate borrowing to BorrowingService
        BorrowingBookResult result =
                borrowingService.borrowBook(this, book);

        System.out.println("Success: " + result.isSuccess()
                + ": " + result.getMessage());
    }

    // changed PaperBook to Book
    public void returnBook(Book book) {
        // Part 7: Delegate returning to BorrowingService
        BorrowingBookResult result =
                borrowingService.returnBook(this, book);

        System.out.println("Success: " + result.isSuccess()
                + ": " + result.getMessage());
    }

    public void listBorrowedBooks() {
        // changed PaperBook to Book
        for (Book book : borrowedBooks)
            System.out.println(book); // book.toString()
    }

    public int borrowedBooksCount() {
        return borrowedBooks.size();
    }

    public void returnAllBooks() {
        // changed PaperBook to Book
        Iterator<Book> bookIterator = borrowedBooks.iterator();

        while (bookIterator.hasNext()) {
            Book book = bookIterator.next(); // changed PaperBook to Book
            book.setIsAvailable(true);
        }

        borrowedBooks.clear(); // clear array of borrowed books
    }
}

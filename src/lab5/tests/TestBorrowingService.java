package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab5.Book;
import lab5.PaperBook;
import lab5.Member;
import lab5.BorrowingService;
import lab5.BorrowingServiceAPI;
import lab5.BorrowingBookResult;

class TestBorrowingService {

    Member member1;
    Member member2;
    Book book;
    BorrowingServiceAPI service;

    @BeforeEach
    void setUp() {
        member1 = new Member("Alice");
        member2 = new Member("Bob");
        book = new PaperBook("Dune");
        service = new BorrowingService();
    }

    @Test
    void borrowBookSuccessfully() {
        BorrowingBookResult result =
                service.borrowBook(member1, book);

        assertTrue(result.isSuccess());
        assertEquals("Book borrowed successfully.",
                result.getMessage());

        assertFalse(book.getIsAvailable());
        assertEquals(1, member1.borrowedBooksCount());
    }

    @Test
    void borrowSameBookTwice() {
        service.borrowBook(member1, book);

        BorrowingBookResult result =
                service.borrowBook(member1, book);

        assertFalse(result.isSuccess());
        assertEquals("You have already borrowed this book.",
                result.getMessage());

        assertEquals(1, member1.borrowedBooksCount());
    }

    @Test
    void borrowUnavailableBook() {
        service.borrowBook(member1, book);

        BorrowingBookResult result =
                service.borrowBook(member2, book);

        assertFalse(result.isSuccess());
        assertEquals("Book is currently unavailable.",
                result.getMessage());

        assertEquals(0, member2.borrowedBooksCount());
        assertEquals(1, member1.borrowedBooksCount());
    }

    @Test
    void returnBookSuccessfully() {
        service.borrowBook(member1, book);

        BorrowingBookResult result =
                service.returnBook(member1, book);

        assertTrue(result.isSuccess());
        assertEquals("Book returned successfully.",
                result.getMessage());

        assertTrue(book.getIsAvailable());
        assertEquals(0, member1.borrowedBooksCount());
    }

    @Test
    void returnBookNotBorrowed() {
        service.borrowBook(member1, book);

        BorrowingBookResult result =
                service.returnBook(member2, book);

        assertFalse(result.isSuccess());
        assertEquals(
                "You have not borrowed this book or it has already been returned.",
                result.getMessage());

        assertFalse(book.getIsAvailable());
        assertEquals(1, member1.borrowedBooksCount());
    }

    @Test
    void returnSameBookTwice() {
        service.borrowBook(member1, book);
        service.returnBook(member1, book);

        BorrowingBookResult result =
                service.returnBook(member1, book);

        assertFalse(result.isSuccess());
        assertEquals(
                "You have not borrowed this book or it has already been returned.",
                result.getMessage());

        assertTrue(book.getIsAvailable());
        assertEquals(0, member1.borrowedBooksCount());
    }

    @Test
    void borrowingLimitReached() {
        Book book2 = new PaperBook("Book 2");
        Book book3 = new PaperBook("Book 3");
        Book book4 = new PaperBook("Book 4");

        assertTrue(service.borrowBook(member1, book).isSuccess());
        assertTrue(service.borrowBook(member1, book2).isSuccess());
        assertTrue(service.borrowBook(member1, book3).isSuccess());

        BorrowingBookResult result =
                service.borrowBook(member1, book4);

        assertFalse(result.isSuccess());
        assertEquals("Borrowing limit of 3 books reached.",
                result.getMessage());

        assertEquals(3, member1.borrowedBooksCount());
        assertTrue(book4.getIsAvailable());
    }

    @Test
    void borrowAfterReturningBook() {
        Book book2 = new PaperBook("Book 2");
        Book book3 = new PaperBook("Book 3");
        Book book4 = new PaperBook("Book 4");

        service.borrowBook(member1, book);
        service.borrowBook(member1, book2);
        service.borrowBook(member1, book3);

        assertTrue(service.returnBook(member1, book).isSuccess());
        assertTrue(service.borrowBook(member1, book4).isSuccess());

        assertEquals(3, member1.borrowedBooksCount());
    }

    @Test
    void invalidInput() {
        assertFalse(service.borrowBook(null, book).isSuccess());
        assertFalse(service.borrowBook(member1, null).isSuccess());

        assertFalse(service.returnBook(null, book).isSuccess());
        assertFalse(service.returnBook(member1, null).isSuccess());

        assertTrue(book.getIsAvailable());
        assertEquals(0, member1.borrowedBooksCount());
    }
}
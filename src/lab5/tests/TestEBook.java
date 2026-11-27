package lab5.tests;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import lab5.Book;
import lab5.EBook;
import lab5.Member;

public class TestEBook {

    @Test
    public void testBorrowAndReturnEBook() {
        Book ebook = new EBook("Java Programming", "PDF");
        Member member = new Member("Alice");

        // Initially, the eBook should be available
        assertTrue(ebook.getIsAvailable());

        // Borrow the eBook
        member.borrowBook(ebook);
        assertFalse(ebook.getIsAvailable());

        // Return the eBook
        member.returnBook(ebook);
        assertTrue(ebook.getIsAvailable());
    }
}
package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import lab5.Book;
import lab5.AudioBook;
import lab5.Member;

public class TestAudioBook {

    @Test
    public void testBorrowAndReturnAudioBook() {
        Book audioBook = new AudioBook("Learning Java");
        Member member = new Member("Alice");

        // Initially, the audiobook should be available
        assertTrue(audioBook.getIsAvailable());

        // Borrow the audiobook
        member.borrowBook(audioBook);
        assertFalse(audioBook.getIsAvailable());

        // Return the audiobook
        member.returnBook(audioBook);
        assertTrue(audioBook.getIsAvailable());
    }
}
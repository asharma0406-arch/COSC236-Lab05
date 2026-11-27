
package lab5.tests;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import lab5.*;

class TestBookFactories {

    @Test
    void testFactoriesCreateCorrectBookTypes() {

        Book paperBook =
                new PaperBookFactory().createBook("Dune");

        Book eBook =
                new EBookFactory().createBook("1984");

        Book audioBook =
                new AudioBookFactory().createBook("Moby Dick");

        assertInstanceOf(PaperBook.class, paperBook);
        assertInstanceOf(EBook.class, eBook);
        assertInstanceOf(AudioBook.class, audioBook);
    }

    @Test
    void testUnsupportedFactory() {

        LibrarianController controller =
                new LibrarianController();

        assertThrows(IllegalArgumentException.class,
                () -> controller.addBook(null, "Unsupported"));
    }
}

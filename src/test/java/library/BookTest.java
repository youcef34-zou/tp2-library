package library;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BookTest {
    @Test
    void booksWithSameIsbnAreEqual() {
        assertEquals(new Book("1", "A", 2000), new Book("1", "B", 2001));
    }
}

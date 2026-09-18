package unitTests;

import org.example.Paiment;
import org.example.PaimentCollection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PaimentCollectionTest {

    private PaimentCollection collection;
    private Paiment p1;
    private Paiment p2;
    private Paiment p3;

    private static Date date(String value) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(value);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static Paiment createPaiment(String date, String salary) {
        return new Paiment(
                date(date),
                new BigDecimal(salary),
                20, 20,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }

    @BeforeEach
    void setUp() {
        collection = new PaimentCollection();
        p1 = createPaiment("2020-01-01", "1000");
        p2 = createPaiment("2020-01-02", "2000");
        p3 = createPaiment("2020-01-03", "3000");
    }

    // ---------------- constructors ----------------

    @Test
    void constructor_default_positive() {
        PaimentCollection c = new PaimentCollection();
        assertEquals(0, c.size());
    }

    @Test
    void constructor_capacity_positive() {
        PaimentCollection c = new PaimentCollection(5);
        assertEquals(0, c.size());
    }

    @Test
    void constructor_capacity_zero_positive() {
        PaimentCollection c = new PaimentCollection(0);
        assertEquals(0, c.size());
    }

    @Test
    void constructor_capacity_negative() {
        assertThrows(IllegalArgumentException.class, () -> new PaimentCollection(-1));
    }

    // ---------------- add ----------------

    @Test
    void add_positive() {
        collection.add(p1);
        assertEquals(1, collection.size());
        assertSame(p1, collection.get(0));

        collection.add(p2);
        assertEquals(2, collection.size());
        assertSame(p2, collection.get(1));
    }

    @Test
    void add_null_negative() {
        assertThrows(IllegalArgumentException.class, () -> collection.add(null));
    }

    @Test
    void add_grow_positive() {
        PaimentCollection c = new PaimentCollection(2);
        for (int i = 0; i < 20; i++) {
            c.add(createPaiment("2020-01-01", String.valueOf(i)));
        }
        assertEquals(20, c.size());
        for (int i = 0; i < 20; i++) {
            assertEquals(new BigDecimal(String.valueOf(i)), c.get(i).getSalary());
        }
    }

    @Test
    void add_grow_from_zero_capacity_positive() {
        PaimentCollection c = new PaimentCollection(0);
        c.add(p1);
        assertEquals(1, c.size());
        assertSame(p1, c.get(0));
    }

    // ---------------- size ----------------

    @Test
    void size_positive() {
        assertEquals(0, collection.size());
        collection.add(p1);
        assertEquals(1, collection.size());
        collection.add(p2);
        assertEquals(2, collection.size());
    }

    // ---------------- get ----------------

    @Test
    void get_positive() {
        collection.add(p1);
        collection.add(p2);
        assertSame(p1, collection.get(0));
        assertSame(p2, collection.get(1));
    }

    @Test
    void get_negative_index() {
        collection.add(p1);
        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(-1));
    }

    @Test
    void get_index_out_of_range() {
        collection.add(p1);
        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(1));
    }

    @Test
    void get_empty_collection() {
        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(0));
    }

    // ---------------- iterator ----------------

    @Test
    void iterator_hasNext_positive() {
        collection.add(p1);
        collection.add(p2);
        Iterator<Paiment> it = collection.iterator();
        assertTrue(it.hasNext());
        it.next();
        assertTrue(it.hasNext());
        it.next();
        assertFalse(it.hasNext());
    }

    @Test
    void iterator_hasNext_empty() {
        Iterator<Paiment> it = collection.iterator();
        assertFalse(it.hasNext());
    }

    @Test
    void iterator_next_positive() {
        collection.add(p1);
        collection.add(p2);
        Iterator<Paiment> it = collection.iterator();
        assertSame(p1, it.next());
        assertSame(p2, it.next());
    }

    @Test
    void iterator_next_negative() {
        collection.add(p1);
        Iterator<Paiment> it = collection.iterator();
        it.next();
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void iterator_next_on_empty_negative() {
        Iterator<Paiment> it = collection.iterator();
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void iterator_remove_positive() {
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        Iterator<Paiment> it = collection.iterator();
        it.next(); // p1
        it.remove();

        assertEquals(2, collection.size());
        assertSame(p2, collection.get(0));
        assertSame(p3, collection.get(1));
    }

    @Test
    void iterator_remove_multiple_positive() {
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        Iterator<Paiment> it = collection.iterator();

        assertSame(p1, it.next()); // p1
        it.remove();               // [p2, p3]

        assertSame(p2, it.next()); // после сдвига cursor=0, снова p2
        it.remove();               // [p3]

        assertEquals(1, collection.size());
        assertSame(p3, collection.get(0));
    }

    @Test
    void iterator_remove_all_positive() {
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        Iterator<Paiment> it = collection.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }

        assertEquals(0, collection.size());
        assertFalse(collection.iterator().hasNext());
    }

    @Test
    void iterator_remove_without_next_negative() {
        collection.add(p1);
        Iterator<Paiment> it = collection.iterator();
        assertThrows(IllegalStateException.class, it::remove);
    }

    @Test
    void iterator_remove_twice_negative() {
        collection.add(p1);
        collection.add(p2);
        Iterator<Paiment> it = collection.iterator();
        it.next();
        it.remove();
        assertThrows(IllegalStateException.class, it::remove);
    }

    @Test
    void iterator_remove_after_end_negative() {
        collection.add(p1);
        Iterator<Paiment> it = collection.iterator();
        it.next();
        it.remove();
        assertThrows(IllegalStateException.class, it::remove);
    }

    // ---------------- for-each ----------------

    @Test
    void forEach_positive() {
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        int count = 0;
        for (Paiment p : collection) {
            assertNotNull(p);
            count++;
        }
        assertEquals(3, count);
    }

    @Test
    void forEach_empty() {
        int count = 0;
        for (Paiment p : collection) {
            count++;
        }
        assertEquals(0, count);
    }

    @Test
    void forEach_after_remove() {
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        Iterator<Paiment> it = collection.iterator();
        it.next();
        it.remove();

        int count = 0;
        for (Paiment p : collection) {
            count++;
        }
        assertEquals(2, count);
    }
}
package unitTests;

import org.example.Paiment;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PaimentTest {

    private static Paiment paiment;

    @BeforeAll public static void initialize() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        paiment = new Paiment(
                sdf.parse("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );
        paiment.calculateAccruedAmount();
        paiment.calculateWithheldAmount();
    }

    @Test
    void getHireDate() {
        long now = System.currentTimeMillis();
        Paiment paiment = new Paiment(null, null, 0, 0, null, null);
        assertTrue(Math.abs(paiment.getHireDate().getTime() - now) < 1000);
    }

    @Test
    void getWorkedDays() {
        assertEquals(15, paiment.getWorkedDays());
    }

    @Test
    void getWorkingDays() {
        assertEquals(20, paiment.getWorkingDays());
    }

    @Test
    void getAccruedAmount() {
    }

    @Test
    void getDeductionsPercent() {
    }

    @Test
    void getPremiumPercent() {
    }

    @Test
    void getSalary() {
    }

    @Test
    void getWithheldAmount() {
    }

    @Test
    void calculateAccruedAmount() {
    }

    @Test
    void calculateWithheldAmount() {
    }

    @Test
    void calculateNetAmount() {
    }

    @Test
    void compareTo() {
    }

    @Test
    void comparator() {
    }

    @Test
    void testComparator() {
    }

    @Test
    void fromString() {
    }

    @Test
    void testToString() {
    }
}
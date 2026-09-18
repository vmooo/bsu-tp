package unitTests;

import org.example.Paiment;
import org.example.Paiment.SortField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PaimentTest {

    private static Paiment paiment;

    @BeforeAll
    public static void initialize() {
        paiment = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );
        paiment.calculateAccruedAmount();
        paiment.calculateWithheldAmount();
    }

    private static Date date(String value) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(value);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static Paiment createSmall() {
        Paiment p = new Paiment(
                date("2020-01-01"),
                new BigDecimal("1000"),
                20, 10,
                new BigDecimal("5"),
                new BigDecimal("10")
        );
        p.calculateAccruedAmount();
        p.calculateWithheldAmount();
        return p;
    }

    private static Paiment createLarge() {
        Paiment p = new Paiment(
                date("2021-01-01"),
                new BigDecimal("2000"),
                21, 20,
                new BigDecimal("10"),
                new BigDecimal("20")
        );
        p.calculateAccruedAmount();
        p.calculateWithheldAmount();
        return p;
    }

    // ---------------- constructor ----------------

    @Test
    void constructor_positive() {
        Date hire = date("2021-05-20");
        BigDecimal salary = new BigDecimal("2000");
        BigDecimal premium = new BigDecimal("5");
        BigDecimal deductions = new BigDecimal("12");

        Paiment p = new Paiment(hire, salary, 21, 10, premium, deductions);

        assertEquals(hire, p.getHireDate());
        assertEquals(salary, p.getSalary());
        assertEquals(21, p.getWorkingDays());
        assertEquals(10, p.getWorkedDays());
        assertEquals(premium, p.getPremiumPercent());
        assertEquals(deductions, p.getDeductionsPercent());
        assertNull(p.getAccruedAmount());
        assertNull(p.getWithheldAmount());
    }

    @Test
    void constructor_negative_nullDefaults() {
        long now = System.currentTimeMillis();

        Paiment p = new Paiment(null, null, -5, -10, null, null);

        assertNotNull(p.getHireDate());
        assertTrue(Math.abs(p.getHireDate().getTime() - now) < 1000);
        assertEquals(BigDecimal.ZERO, p.getSalary());
        assertEquals(-5, p.getWorkingDays());
        assertEquals(-10, p.getWorkedDays());
        assertEquals(BigDecimal.ZERO, p.getPremiumPercent());
        assertEquals(BigDecimal.ZERO, p.getDeductionsPercent());
    }

    // ---------------- getters ----------------

    @Test
    void getHireDate() {
        assertEquals(date("2020-01-15"), paiment.getHireDate());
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
        assertEquals(new BigDecimal("825.00"), paiment.getAccruedAmount());
    }

    @Test
    void getDeductionsPercent() {
        assertEquals(new BigDecimal("13"), paiment.getDeductionsPercent());
    }

    @Test
    void getPremiumPercent() {
        assertEquals(new BigDecimal("10"), paiment.getPremiumPercent());
    }

    @Test
    void getSalary() {
        assertEquals(new BigDecimal("1000"), paiment.getSalary());
    }

    @Test
    void getWithheldAmount() {
        assertEquals(new BigDecimal("107.25"), paiment.getWithheldAmount());
    }

    // ---------------- calculations ----------------

    @Test
    void calculateAccruedAmount_positive() {
        Paiment p = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        BigDecimal accrued = p.calculateAccruedAmount();

        assertEquals(new BigDecimal("825.00"), accrued);
        assertEquals(new BigDecimal("825.00"), p.getAccruedAmount());
    }

    @Test
    void calculateAccruedAmount_negative() {
        Paiment zeroDays = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                0, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        Paiment negativeDays = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                -1, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        assertEquals(new BigDecimal("0.00"), zeroDays.calculateAccruedAmount());
        assertEquals(new BigDecimal("0.00"), negativeDays.calculateAccruedAmount());
    }

    @Test
    void calculateWithheldAmount_positive() {
        Paiment p = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        BigDecimal withheld = p.calculateWithheldAmount();

        assertEquals(new BigDecimal("107.25"), withheld);
        assertEquals(new BigDecimal("107.25"), p.getWithheldAmount());
    }

    @Test
    void calculateWithheldAmount_negative() {
        Paiment p = new Paiment(
                date("2020-01-15"),
                BigDecimal.ZERO,
                20, 0,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertEquals(new BigDecimal("0.00"), p.calculateWithheldAmount());
    }

    @Test
    void calculateNetAmount_positive() {
        Paiment p = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        assertEquals(new BigDecimal("717.75"), p.calculateNetAmount());
    }

    @Test
    void calculateNetAmount_negative() {
        Paiment p = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 20,
                BigDecimal.ZERO,
                new BigDecimal("150")
        );

        assertEquals(new BigDecimal("-500.00"), p.calculateNetAmount());
    }

    // ---------------- compareTo ----------------

    @Test
    void compareTo_positive() {
        Paiment base = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        Paiment same = new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        assertEquals(0, base.compareTo(same));

        assertTrue(base.compareTo(new Paiment(
                date("2020-02-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        )) < 0);

        assertTrue(base.compareTo(new Paiment(
                date("2020-01-15"),
                new BigDecimal("1001"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        )) < 0);

        assertTrue(base.compareTo(new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                21, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        )) < 0);

        assertTrue(base.compareTo(new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 16,
                new BigDecimal("10"),
                new BigDecimal("13")
        )) < 0);

        assertTrue(base.compareTo(new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("11"),
                new BigDecimal("13")
        )) < 0);

        assertTrue(base.compareTo(new Paiment(
                date("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("14")
        )) < 0);
    }

    @Test
    void compareTo_negative() {
        assertEquals(1, paiment.compareTo(null));
    }

    // ---------------- comparators ----------------

    @Test
    void comparator() {
        Paiment small = createSmall();
        Paiment large = createLarge();

        for (SortField field : SortField.values()) {
            Comparator<Paiment> comparator = Paiment.comparator(field);
            assertNotNull(comparator);
            assertTrue(comparator.compare(small, large) < 0, "Field: " + field);
        }

        assertThrows(NullPointerException.class, () -> Paiment.comparator(null));
    }

    @Test
    void testComparator() {
        Paiment small = createSmall();
        Paiment large = createLarge();

        for (SortField field : SortField.values()) {
            Comparator<Paiment> asc = Paiment.comparator(field, true);
            Comparator<Paiment> desc = Paiment.comparator(field, false);

            assertTrue(asc.compare(small, large) < 0, "Ascending field: " + field);
            assertTrue(desc.compare(small, large) > 0, "Descending field: " + field);
        }

        assertThrows(NullPointerException.class, () -> Paiment.comparator(null, true));
    }

    // ---------------- fromString ----------------

    @Test
    void fromString_positive() {
        String str = paiment.toString();
        Paiment parsed = Paiment.fromString(str);

        assertEquals(paiment.getHireDate(), parsed.getHireDate());
        assertEquals(paiment.getSalary(), parsed.getSalary());
        assertEquals(paiment.getWorkingDays(), parsed.getWorkingDays());
        assertEquals(paiment.getWorkedDays(), parsed.getWorkedDays());
        assertEquals(paiment.getPremiumPercent(), parsed.getPremiumPercent());
        assertEquals(paiment.getDeductionsPercent(), parsed.getDeductionsPercent());
        assertEquals(paiment.getAccruedAmount(), parsed.getAccruedAmount());
        assertEquals(paiment.getWithheldAmount(), parsed.getWithheldAmount());

        Paiment parsedNulls = Paiment.fromString(
                "Paiment{hireDate=2020-01-15, salary=1000, workingDays=20, workedDays=15, " +
                        "premiumPercent=10%, deductionsPercent=13%, accruedAmount=null, withheldAmount=null}"
        );

        assertNull(parsedNulls.getAccruedAmount());
        assertNull(parsedNulls.getWithheldAmount());
    }

    @Test
    void fromString_negative() {
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString(null));
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString("bad"));
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString("Paiment{hireDate=not-a-date}"));
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString("Paiment{salary=abc}"));
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString("Paiment{workingDays=abc}"));
        assertThrows(IllegalArgumentException.class, () -> Paiment.fromString("Paiment{premiumPercent=abc%}"));
    }

    // ---------------- toString ----------------

    @Test
    void testToString() {
        String expected = "Paiment{" +
                "hireDate=2020-01-15" +
                ", salary=1000" +
                ", workingDays=20" +
                ", workedDays=15" +
                ", premiumPercent=10%" +
                ", deductionsPercent=13%" +
                ", accruedAmount=825.00" +
                ", withheldAmount=107.25" +
                '}';

        assertEquals(expected, paiment.toString());
    }

    // ---------------- enum SortField ----------------

    @Test
    void sortFieldGetDisplayName() {
        assertEquals("Hire date", SortField.HIRE_DATE.getDisplayName());
        assertEquals("Salary", SortField.SALARY.getDisplayName());
        assertEquals("Working days", SortField.WORKING_DAYS.getDisplayName());
        assertEquals("Worked days", SortField.WORKED_DAYS.getDisplayName());
        assertEquals("Premium percent", SortField.PREMIUM_PERCENT.getDisplayName());
        assertEquals("Deductions percent", SortField.DEDUCTIONS_PERCENT.getDisplayName());
        assertEquals("Accrued amount", SortField.ACCRUED_AMOUNT.getDisplayName());
        assertEquals("Withheld amount", SortField.WITHHELD_AMOUNT.getDisplayName());
    }

    @Test
    void sortFieldToString() {
        assertEquals("Hire date", SortField.HIRE_DATE.toString());
        assertEquals("Salary", SortField.SALARY.toString());
        assertEquals("Accrued amount", SortField.ACCRUED_AMOUNT.toString());
    }

    @Test
    void sortFieldValueOf_negative() {
        assertThrows(IllegalArgumentException.class, () -> SortField.valueOf("UNKNOWN"));
    }
}
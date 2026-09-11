package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Represents a payroll record for an employee.
 * <p>
 * Stores information about the hire date, salary, working days,
 * worked days, premium and deduction percentages, as well as the
 * calculated accrued and withheld amounts.
 * <p>
 * Implements {@link Comparable} to provide a natural ordering based on
 * hire date, salary, working days, worked days, premium percent, and
 * deductions percent (in that order). Additional orderings are available
 * through the {@link #comparator(SortField)} factory methods.
 *
 * @author Ivan Mikholap
 * @version 1.0
 */
public class Paiment implements Comparable<Paiment> {

    /**
     * Fields that can be used for sorting with {@link #comparator(SortField)}.
     * <p>
     * Each constant carries a human-readable display name that can be used
     * in user interfaces or logs.
     *
     * @author Ivan Mikholap
     * @version 1.0
     */
    public enum SortField {

        /** Sort by hire date. */
        HIRE_DATE("Hire date"),

        /** Sort by salary. */
        SALARY("Salary"),

        /** Sort by number of working days in the period. */
        WORKING_DAYS("Working days"),

        /** Sort by number of days actually worked. */
        WORKED_DAYS("Worked days"),

        /** Sort by premium percentage. */
        PREMIUM_PERCENT("Premium percent"),

        /** Sort by deductions percentage. */
        DEDUCTIONS_PERCENT("Deductions percent"),

        /** Sort by accrued amount. */
        ACCRUED_AMOUNT("Accrued amount"),

        /** Sort by withheld amount. */
        WITHHELD_AMOUNT("Withheld amount");

        /** Human-readable name of the sort field. */
        private final String displayName;

        /**
         * Constructs a {@code SortField} with the specified human-readable name.
         *
         * @param displayName the display name of the sort field; must not be {@code null}
         */
        SortField(String displayName) {
            this.displayName = displayName;
        }

        /**
         * Returns the human-readable name of this sort field.
         *
         * @return the display name, never {@code null}
         */
        public String getDisplayName() {
            return displayName;
        }

        /**
         * Returns the display name of this sort field.
         *
         * @return the display name, never {@code null}
         */
        @Override
        public String toString() {
            return displayName;
        }
    }

    /** The date when the employee was hired. */
    private Date hireDate;

    /** The base monthly salary of the employee. */
    private BigDecimal salary;

    /** Number of working days in the pay period. */
    private int workingDays;

    /** Number of days actually worked by the employee. */
    private int workedDays;

    /** Premium percentage applied to the base pay (e.g. 10 for 10%). */
    private BigDecimal premiumPercent;

    /** Deductions percentage applied to the accrued amount (e.g. 13 for 13%). */
    private BigDecimal deductionsPercent;

    /** Calculated accrued amount (base pay plus premium). */
    private BigDecimal accruedAmount;

    /** Calculated withheld amount (deductions from the accrued amount). */
    private BigDecimal withheldAmount;

    /**
     * Returns the employee's hire date.
     *
     * @return the hire date, never {@code null}
     */
    public Date getHireDate() {
        return hireDate;
    }

    /**
     * Returns the number of days actually worked.
     *
     * @return the number of worked days
     */
    public int getWorkedDays() {
        return workedDays;
    }

    /**
     * Returns the number of working days in the period.
     *
     * @return the number of working days
     */
    public int getWorkingDays() {
        return workingDays;
    }

    /**
     * Returns the accrued amount (base pay plus premium).
     * May be {@code null} if it has not been calculated yet.
     *
     * @return the accrued amount or {@code null}
     */
    public BigDecimal getAccruedAmount() {
        return accruedAmount;
    }

    /**
     * Returns the deductions percentage.
     *
     * @return the deductions percent, never {@code null}
     */
    public BigDecimal getDeductionsPercent() {
        return deductionsPercent;
    }

    /**
     * Returns the premium percentage.
     *
     * @return the premium percent, never {@code null}
     */
    public BigDecimal getPremiumPercent() {
        return premiumPercent;
    }

    /**
     * Returns the base salary.
     *
     * @return the salary, never {@code null}
     */
    public BigDecimal getSalary() {
        return salary;
    }

    /**
     * Returns the withheld amount. May be {@code null} if it has not
     * been calculated yet.
     *
     * @return the withheld amount or {@code null}
     */
    public BigDecimal getWithheldAmount() {
        return withheldAmount;
    }

    /**
     * Constructs a {@code Paiment} instance.
     * {@code null} arguments are replaced with defaults:
     * current date for {@code hireDate}, and {@link BigDecimal#ZERO}
     * for {@code salary}, {@code premiumPercent} and {@code deductionsPercent}.
     *
     * @param hireDate         the hire date
     * @param salary           the base salary
     * @param workingDays      the number of working days in the period
     * @param workedDays       the number of days actually worked
     * @param premiumPercent   the premium percentage
     * @param deductionsPercent the deductions percentage
     */
    public Paiment(Date hireDate, BigDecimal salary, int workingDays, int workedDays,
                   BigDecimal premiumPercent, BigDecimal deductionsPercent) {
        this.hireDate = hireDate != null ? hireDate : new Date();
        this.salary = salary != null ? salary : BigDecimal.ZERO;
        this.workingDays = workingDays;
        this.workedDays = workedDays;
        this.premiumPercent = premiumPercent != null ? premiumPercent : BigDecimal.ZERO;
        this.deductionsPercent = deductionsPercent != null ? deductionsPercent : BigDecimal.ZERO;
    }

    /**
     * Calculates the accrued amount as
     * {@code (salary * workedDays / workingDays) * (1 + premiumPercent / 100)}.
     * <p>
     * If {@code workingDays <= 0}, the accrued amount is set to zero.
     * The result is rounded to two decimal places using
     * {@link RoundingMode#HALF_UP} and stored in {@link #accruedAmount}.
     *
     * @return the calculated accrued amount
     */
    public BigDecimal calculateAccruedAmount() {
        if (workingDays <= 0) {
            accruedAmount = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            return accruedAmount;
        }

        BigDecimal base = salary
                .multiply(BigDecimal.valueOf(workedDays))
                .divide(BigDecimal.valueOf(workingDays), 2, RoundingMode.HALF_UP);

        BigDecimal premium = base
                .multiply(premiumPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        accruedAmount = base.add(premium).setScale(2, RoundingMode.HALF_UP);
        return accruedAmount;
    }

    /**
     * Calculates the withheld amount as
     * {@code accruedAmount * deductionsPercent / 100}.
     * <p>
     * If the accrued amount has not been calculated yet,
     * {@link #calculateAccruedAmount()} is invoked first.
     * The result is rounded to two decimal places using
     * {@link RoundingMode#HALF_UP} and stored in {@link #withheldAmount}.
     *
     * @return the calculated withheld amount
     */
    public BigDecimal calculateWithheldAmount() {
        if (accruedAmount == null) {
            calculateAccruedAmount();
        }

        withheldAmount = accruedAmount
                .multiply(deductionsPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        return withheldAmount;
    }

    /**
     * Calculates the net amount payable to the employee as
     * {@code accruedAmount - withheldAmount}.
     * <p>
     * Missing components are calculated automatically by invoking
     * {@link #calculateAccruedAmount()} and {@link #calculateWithheldAmount()}.
     * The result is rounded to two decimal places using
     * {@link RoundingMode#HALF_UP}.
     *
     * @return the net amount to be paid out
     */
    public BigDecimal calculateNetAmount() {
        if (accruedAmount == null) {
            calculateAccruedAmount();
        }

        if (withheldAmount == null) {
            calculateWithheldAmount();
        }

        return accruedAmount.subtract(withheldAmount).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Compares this payment with another using the natural ordering:
     * hire date, salary, working days, worked days, premium percent,
     * and deductions percent.
     *
     * @param other the other payment to compare with
     * @return a negative integer, zero, or a positive integer as this
     *         object is less than, equal to, or greater than the specified object
     */
    @Override
    public int compareTo(Paiment other) {
        if (other == null) return 1;

        int result = Comparator.nullsLast(Date::compareTo).compare(this.hireDate, other.hireDate);
        if (result != 0) return result;

        result = Comparator.nullsLast(BigDecimal::compareTo).compare(this.salary, other.salary);
        if (result != 0) return result;

        result = Integer.compare(this.workingDays, other.workingDays);
        if (result != 0) return result;

        result = Integer.compare(this.workedDays, other.workedDays);
        if (result != 0) return result;

        result = Comparator.nullsLast(BigDecimal::compareTo).compare(this.premiumPercent, other.premiumPercent);
        if (result != 0) return result;

        return Comparator.nullsLast(BigDecimal::compareTo).compare(this.deductionsPercent, other.deductionsPercent);
    }

    /**
     * Returns a {@link Comparator} that orders payments by the specified field.
     * {@code null} values are treated as the greatest (placed last).
     *
     * @param field the field to sort by; must not be {@code null}
     * @return a comparator for the given field
     * @throws IllegalArgumentException if {@code field} is unknown
     */
    public static Comparator<Paiment> comparator(SortField field) {
        switch (field) {
            case HIRE_DATE:
                return Comparator.comparing(Paiment::getHireDate, Comparator.nullsLast(Date::compareTo));
            case SALARY:
                return Comparator.comparing(Paiment::getSalary, Comparator.nullsLast(BigDecimal::compareTo));
            case WORKING_DAYS:
                return Comparator.comparingInt(Paiment::getWorkingDays);
            case WORKED_DAYS:
                return Comparator.comparingInt(Paiment::getWorkedDays);
            case PREMIUM_PERCENT:
                return Comparator.comparing(Paiment::getPremiumPercent, Comparator.nullsLast(BigDecimal::compareTo));
            case DEDUCTIONS_PERCENT:
                return Comparator.comparing(Paiment::getDeductionsPercent, Comparator.nullsLast(BigDecimal::compareTo));
            case ACCRUED_AMOUNT:
                return Comparator.comparing(Paiment::getAccruedAmount, Comparator.nullsLast(BigDecimal::compareTo));
            case WITHHELD_AMOUNT:
                return Comparator.comparing(Paiment::getWithheldAmount, Comparator.nullsLast(BigDecimal::compareTo));
            default:
                throw new IllegalArgumentException("Unknown sort field: " + field);
        }
    }

    /**
     * Returns a {@link Comparator} that orders payments by the specified field
     * in ascending or descending order.
     *
     * @param field     the field to sort by; must not be {@code null}
     * @param ascending {@code true} for ascending order, {@code false} for descending
     * @return a comparator for the given field and direction
     */
    public static Comparator<Paiment> comparator(SortField field, boolean ascending) {
        Comparator<Paiment> comparator = comparator(field);
        return ascending ? comparator : comparator.reversed();
    }

    /**
     * Parses a {@code Paiment} from a string previously produced by
     * {@link #toString()}.
     * <p>
     * Missing fields are left at their default values. The strings
     * {@code "null"} (optionally followed by {@code '%'}) are interpreted
     * as absent values.
     *
     * @param str the string to parse
     * @return the parsed {@code Paiment}
     * @throws IllegalArgumentException if the string is {@code null},
     *         has an invalid format, or contains unparseable values
     */
    public static Paiment fromString(String str) {
        if (str == null || !str.startsWith("Paiment{") || !str.endsWith("}")) {
            throw new IllegalArgumentException("Invalid format: " + str);
        }

        String content = str.substring("Paiment{".length(), str.length() - 1);
        String[] parts = content.split(", ");

        Date hireDate = null;
        BigDecimal salary = null;
        int workingDays = 0;
        int workedDays = 0;
        BigDecimal premiumPercent = null;
        BigDecimal deductionsPercent = null;
        BigDecimal accruedAmount = null;
        BigDecimal withheldAmount = null;

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        for (String part : parts) {
            int eq = part.indexOf('=');
            if (eq == -1) continue;

            String key = part.substring(0, eq).trim();
            String value = part.substring(eq + 1).trim();

            if (value.endsWith("%")) {
                value = value.substring(0, value.length() - 1);
            }

            switch (key) {
                case "hireDate":
                    if (!"null".equals(value)) {
                        try {
                            hireDate = dateFormat.parse(value);
                        } catch (Exception e) {
                            throw new IllegalArgumentException("Invalid hireDate: " + value, e);
                        }
                    }
                    break;
                case "salary":
                    if (!"null".equals(value)) {
                        salary = new BigDecimal(value);
                    }
                    break;
                case "workingDays":
                    workingDays = Integer.parseInt(value);
                    break;
                case "workedDays":
                    workedDays = Integer.parseInt(value);
                    break;
                case "premiumPercent":
                    if (!"null".equals(value)) {
                        premiumPercent = new BigDecimal(value);
                    }
                    break;
                case "deductionsPercent":
                    if (!"null".equals(value)) {
                        deductionsPercent = new BigDecimal(value);
                    }
                    break;
                case "accruedAmount":
                    if (!"null".equals(value)) {
                        accruedAmount = new BigDecimal(value);
                    }
                    break;
                case "withheldAmount":
                    if (!"null".equals(value)) {
                        withheldAmount = new BigDecimal(value);
                    }
                    break;
            }
        }

        Paiment p = new Paiment(hireDate, salary, workingDays, workedDays, premiumPercent, deductionsPercent);
        p.accruedAmount = accruedAmount;
        p.withheldAmount = withheldAmount;
        return p;
    }

    /**
     * Returns a string representation of this payment.
     * <p>
     * The output is compatible with {@link #fromString(String)}.
     *
     * @return a string representation of this object
     */
    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = (hireDate != null) ? dateFormat.format(hireDate) : "null";

        return "Paiment{" +
                "hireDate=" + formattedDate +
                ", salary=" + salary +
                ", workingDays=" + workingDays +
                ", workedDays=" + workedDays +
                ", premiumPercent=" + premiumPercent + "%" +
                ", deductionsPercent=" + deductionsPercent + "%" +
                ", accruedAmount=" + accruedAmount +
                ", withheldAmount=" + withheldAmount +
                '}';
    }
}
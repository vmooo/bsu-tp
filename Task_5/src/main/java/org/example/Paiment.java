package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Comparator;

public class Paiment implements Comparable<Paiment> {

    private Date hireDate;
    private BigDecimal salary;
    private int workingDays;
    private int workedDays;
    private BigDecimal premiumPercent;
    private BigDecimal deductionsPercent;
    private BigDecimal accruedAmount;
    private BigDecimal withheldAmount;

    public Date getHireDate() {
        return hireDate;
    }

    public int getWorkedDays() {
        return workedDays;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public BigDecimal getAccruedAmount() {
        return accruedAmount;
    }

    public BigDecimal getDeductionsPercent() {
        return deductionsPercent;
    }

    public BigDecimal getPremiumPercent() {
        return premiumPercent;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public BigDecimal getWithheldAmount() {
        return withheldAmount;
    }

    public Paiment(Date hireDate, BigDecimal salary, int workingDays, int workedDays,
                   BigDecimal premiumPercent, BigDecimal deductionsPercent) {
        this.hireDate = hireDate != null ? hireDate : new Date();
        this.salary = salary != null ? salary : BigDecimal.ZERO;
        this.workingDays = workingDays;
        this.workedDays = workedDays;
        this.premiumPercent = premiumPercent != null ? premiumPercent : BigDecimal.ZERO;
        this.deductionsPercent = deductionsPercent != null ? deductionsPercent : BigDecimal.ZERO;
    }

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
                    if (value.endsWith("%")) {
                        value = value.substring(0, value.length() - 1);
                    }
                    if (!"null".equals(value)) {
                        premiumPercent = new BigDecimal(value);
                    }
                    break;
                case "deductionsPercent":
                    if (value.endsWith("%")) {
                        value = value.substring(0, value.length() - 1);
                    }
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

    public BigDecimal calculateWithheldAmount() {
        if (accruedAmount == null) {
            calculateAccruedAmount();
        }

        withheldAmount = accruedAmount
                .multiply(deductionsPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        return withheldAmount;
    }

    public BigDecimal calculateNetAmount() {
        if (accruedAmount == null) {
            calculateAccruedAmount();
        }

        if (withheldAmount == null) {
            calculateWithheldAmount();
        }

        return accruedAmount.subtract(withheldAmount).setScale(2, RoundingMode.HALF_UP);
    }

    public enum SortField {
        HIRE_DATE,
        SALARY,
        WORKING_DAYS,
        WORKED_DAYS,
        PREMIUM_PERCENT,
        DEDUCTIONS_PERCENT,
        ACCRUED_AMOUNT,
        WITHHELD_AMOUNT
    }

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

    public static Comparator<Paiment> comparator(SortField field, boolean ascending) {
        Comparator<Paiment> comparator = comparator(field);
        return ascending ? comparator : comparator.reversed();
    }
}



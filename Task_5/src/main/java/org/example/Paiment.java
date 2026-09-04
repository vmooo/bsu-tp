package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Paiment {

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
                '}';
    }
}

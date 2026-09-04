package org.example;

import java.math.BigDecimal;

public class Paiment {

    private int hireDate;
    private BigDecimal salary;
    private int workingDays;
    private int workedDays;
    private BigDecimal premiumPercent;
    private BigDecimal deductionsPercent;
    private BigDecimal accruedAmount;
    private BigDecimal withheldAmount;

    public int getHireDate() {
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


}

package org.example;

import java.math.BigDecimal;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Date date = new Date(2000, 20, 2);
        BigDecimal baseSalary = new BigDecimal("1500.00");
        BigDecimal premium = new BigDecimal("15.5");
        BigDecimal deductions = new BigDecimal("13.0");

        Paiment employeePayment = new Paiment(
                date,
                baseSalary,
                22,
                20,
                premium,
                deductions
        );

        System.out.println(employeePayment.toString());
    }
}
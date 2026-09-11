package org.example;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Demonstrates the capabilities of the {@link Paiment} and
 * {@link PaimentCollection} classes.
 * <p>
 * The class contains a set of example scenarios covering:
 * <ul>
 *     <li>creating {@link Paiment} instances and calculating accrued,
 *         withheld and net amounts;</li>
 *     <li>natural sorting via {@link Comparable};</li>
 *     <li>custom sorting via {@link Paiment#comparator(Paiment.SortField)}
 *         and {@link Paiment#comparator(Paiment.SortField, boolean)};</li>
 *     <li>iterating over a {@link PaimentCollection};</li>
 *     <li>serializing and deserializing a {@code Paiment} using
 *         {@link Paiment#toString()} and {@link Paiment#fromString(String)}.</li>
 * </ul>
 *
 * @author Mikholap Ivan
 * @version 1.0
 */
public class Main {

    /**
     * Test method
     * {@code TestFromString()} of class{@code Paiment}
     * @throws ParseException
     */
     public static void TestFromString() throws ParseException {
         SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

         // 1. Создаём исходный объект с ненулевыми значениями
         Paiment original = new Paiment(
                 sdf.parse("2020-01-15"),
                 new BigDecimal("1000"),
                 20, 15,
                 new BigDecimal("10"),
                 new BigDecimal("13")
         );
         original.calculateAccruedAmount();
         original.calculateWithheldAmount();

         String str = original.toString();
         System.out.println("Оригинал: " + str);

         Paiment parsed = Paiment.fromString(str);
         System.out.println("Парсинг: " + parsed);

         boolean equal = sdf.format(original.getHireDate()).equals(sdf.format(parsed.getHireDate()))
                 && original.getSalary().compareTo(parsed.getSalary()) == 0
                 && original.getWorkingDays() == parsed.getWorkingDays()
                 && original.getWorkedDays() == parsed.getWorkedDays()
                 && original.getPremiumPercent().compareTo(parsed.getPremiumPercent()) == 0
                 && original.getDeductionsPercent().compareTo(parsed.getDeductionsPercent()) == 0
                 && original.getAccruedAmount().compareTo(parsed.getAccruedAmount()) == 0
                 && original.getWithheldAmount().compareTo(parsed.getWithheldAmount()) == 0;

         System.out.println("Совпадает: " + equal);

         // 2. Проверка строки с null-значениями
         String nullStr = "Paiment{hireDate=null, salary=null, workingDays=0, workedDays=0, "
                 + "premiumPercent=null%, deductionsPercent=null%, accruedAmount=null, withheldAmount=null}";
         System.out.println("\nСтрока с null: " + nullStr);
         Paiment parsedNull = Paiment.fromString(nullStr);
         System.out.println("Результат:    " + parsedNull);

         // 3. Проверка усечённой строки (без некоторых полей)
         String partialStr = "Paiment{hireDate=2021-07-01, salary=1500, workingDays=21, workedDays=18}";
         System.out.println("\nЧастичная строка: " + partialStr);
         Paiment parsedPartial = Paiment.fromString(partialStr);
         System.out.println("Результат:        " + parsedPartial);

         // 4. Проверка неверного формата
         try {
             Paiment.fromString("Invalid string");
         } catch (IllegalArgumentException e) {
             System.out.println("\nОжидаемое исключение: " + e.getMessage());
         }
     }

    /**
     * Test class Paiment
     * @param args
     * @throws ParseException
     */
    public static void main(String[] args) throws ParseException {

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

        employeePayment.calculateAccruedAmount();
        employeePayment.calculateWithheldAmount();

        System.out.println(employeePayment.toString());

        System.out.println("NetAmount=" + employeePayment.calculateNetAmount());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        Paiment p1 = new Paiment(
                sdf.parse("2020-01-15"),
                new BigDecimal("1000"),
                20, 15,
                new BigDecimal("10"),
                new BigDecimal("13")
        );

        Paiment p2 = new Paiment(
                sdf.parse("2019-03-10"),
                new BigDecimal("2000"),
                22, 22,
                new BigDecimal("5"),
                new BigDecimal("15")
        );

        Paiment p3 = new Paiment(
                sdf.parse("2021-07-01"),
                new BigDecimal("1500"),
                21, 18,
                new BigDecimal("8"),
                new BigDecimal("10")
        );

        List<Paiment> list = new ArrayList<>();
        list.add(p1);
        list.add(p2);
        list.add(p3);

        System.out.println("=== Расчёт сумм для p1 ===");
        System.out.println("Начислено: " + p1.calculateAccruedAmount());
        System.out.println("Удержано: " + p1.calculateWithheldAmount());
        System.out.println("На руки:  " + p1.calculateNetAmount());

        System.out.println("\n=== Естественная сортировка (compareTo) ===");
        Collections.sort(list);
        list.forEach(System.out::println);

        System.out.println("\n=== Сортировка по зарплате (Comparator) ===");
        list.sort(Paiment.comparator(Paiment.SortField.SALARY));
        list.forEach(System.out::println);

        System.out.println("\n=== Сортировка по отработанным дням (по убыванию) ===");
        list.sort(Paiment.comparator(Paiment.SortField.WORKED_DAYS, false));
        list.forEach(System.out::println);

        System.out.println("\n=== Сортировка по проценту надбавки ===");
        list.sort(Paiment.comparator(Paiment.SortField.PREMIUM_PERCENT));
        list.forEach(System.out::println);

        System.out.println("\n=== Проверка Iterable ===");

        PaimentCollection collection = new PaimentCollection();
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);

        for (Paiment p : collection) {
            System.out.println(p);
        }

        Iterator<Paiment> it = collection.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        TestFromString();
    }
}
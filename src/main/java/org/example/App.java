package org.example;

import lombok.var;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{

    static List<Integer> listNumbers =  Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

    public static void main( String[] args ) {

        Scanner scanner = new Scanner(System.in);

        var aNumber = readLongConsole(scanner, "Введите первое целое число (a): ");
        var bNumber = readLongConsole(scanner, "Введите второе целое число (b): ");
        System.out.println("\nРезультат:");
        System.out.println("Сравнение: " + StringNumberUtils.compare(aNumber, bNumber));
        System.out.println("Сложение: " + StringNumberUtils.plus(aNumber, bNumber));
        System.out.println("Вычитание: " + StringNumberUtils.subtract(aNumber, bNumber));
        System.out.println("Умножение: " + StringNumberUtils.multiply(aNumber, bNumber));
        System.out.println("Деление: " + StringNumberUtils.divide(aNumber, bNumber) + "\n");

        var aString = readConsole(scanner, "Введите первую строку (a): ");
        var bString = readConsole(scanner, "Введите вторую строку (b): ");
        System.out.println("\nРезультат:");
        System.out.println("Сравнение строк: " + StringNumberUtils.compare(aString, bString) + "\n");

        System.out.println("Вывод всех четных чисел их массива [1, 2, 3, 4, 5, 6, 7, 8, 9,10] " );
        StringNumberUtils.getEvenNumbersFromList(listNumbers);

        scanner.close();
    }

    public static String readConsole(Scanner scanner, String message){
        System.out.print(message);

        return scanner.nextLine();
    }
    public static long readLongConsole(Scanner scanner, String message){
        System.out.print(message);
        while (!scanner.hasNextLong()) {
            System.out.println("Ошибка! Введите целое число: ");
            scanner.next();
        }
        long number = scanner.nextLong();
        scanner.nextLine();

        return number;
    }

}

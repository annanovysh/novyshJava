package org.example;

import lombok.var;

import java.util.List;
import java.util.Objects;

public final class StringNumberUtils {

    private StringNumberUtils() {
        throw new UnsupportedOperationException();
    }

    public static String compare(String aString, String bString){
        if (Objects.equals(aString, bString)) {
            return "Строки идентичны";
        } else {
           return "Строки неидентичны";
        }
    }
    public static String compare(long aNumber, long bNumber){
        if(aNumber < bNumber) {
            return "a<b";
        } else if (aNumber > bNumber){
            return "a>b";
        }
            else {
                return "a=b";
            }
    }

    public static long plus(long aNumber, long bNumber){
        return Math.addExact(aNumber, bNumber);
    }

    public static long subtract(long aNumber,long bNumber){
        return Math.subtractExact(aNumber, bNumber);
    }

    public static long multiply(long aNumber, long bNumber){
        return Math.multiplyExact(aNumber, bNumber);
    }

    public static double divide(long aNumber, long bNumber){
        if(bNumber != 0){
            return (double) aNumber / bNumber;
        } else {
            return Double.NaN;
        }
    }

    public static void getEvenNumbersFromList(List<Integer> listNumbers){
       var hasEvenNumbers = false;
       System.out.print("Чётные числа: ");
       for(Integer number : listNumbers){
           if(number % 2 == 0){
               System.out.print(number +" ");
               hasEvenNumbers = true;
           }
       }

        if (!hasEvenNumbers) System.out.print("чётных чисел нет");
       System.out.println();
    }
}

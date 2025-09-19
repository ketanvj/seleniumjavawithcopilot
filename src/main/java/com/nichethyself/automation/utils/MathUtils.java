package com.nichethyself.automation.utils;

/**
 * Utility class for mathematical operations.
 */
public class MathUtils {
    /**
     * Prints all prime numbers from 1 to n.
     * @param n upper limit
     */
    public static void printPrimeNumbers(int n) {
        for (int num = 2; num <= n; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }
}

/*
 * =====================================================================
 * Problem Statement: Write a Java program to print all Prime Numbers 
 * within a given range [start, end]. (A prime number is a natural number 
 * greater than 1 that has no positive divisors other than 1 and itself.)
 * 
 * Example:
 * Input: start = 10, end = 30
 * Output: [11, 13, 17, 19, 23, 29]
 * Explanation: Each number in the output list has only two positive divisors: 1 and itself.
 * =====================================================================
 */

package numberprograms;

import java.util.ArrayList;
import java.util.List;

public class PrimeNumbersinaRange {

	public static void main(String[] args) {
        int start = 10;
        int end = 30;

        PrimeNumbersinaRange obj = new PrimeNumbersinaRange();
        List<Integer> result = obj.findPrimesInRange(start, end);

        System.out.println("Range: [" + start + ", " + end + "]");
        System.out.println("Prime Numbers: " + result);
    }
	
	public List<Integer> findPrimesInRange(int start, int end) {
        List<Integer> primeNumbers = new ArrayList<>();

        for (int i = Math.max(2, start); i <= end; i++) {
            if (isPrime(i)) {
                primeNumbers.add(i);
            }
        }

        return primeNumbers;
    }
	
	public boolean isPrime(int num) {
        if (num <= 1) {
            return false; 
        }

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false; 
            }
        }

        return true;
    }
}

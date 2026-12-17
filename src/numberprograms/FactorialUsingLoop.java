/*
 * =====================================================================
 * Problem Statement: Write a Java program to calculate the factorial of 
 * a given non-negative integer using a loop.
 * 
 * Example:
 * Input: num = 5
 * Output: 120
 * Explanation: 5! = 5 * 4 * 3 * 2 * 1 = 120.
 * =====================================================================
 */

package numberprograms;

public class FactorialUsingLoop {
	
	public static void main(String[] args) {
        int num = 5;

        FactorialUsingLoop obj = new FactorialUsingLoop();
        long result = obj.calculateFactorial(num);

        System.out.println("Input: " + num);
        System.out.println("Factorial: " + result);
    }
	
	public long calculateFactorial(int num) {
        if (num < 0) {
            return -1L; 
        }

        long factorial = 1L;

        for (int i = 2; i <= num; i++) {
            factorial *= i;
        }

        return factorial;
    }

}

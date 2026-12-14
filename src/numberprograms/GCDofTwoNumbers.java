/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the Greatest Common 
 * Divisor (GCD) of two given integers using the Euclidean algorithm.
 * 
 * Example:
 * Input: a = 48, b = 18
 * Output: 6
 * Explanation: The common divisors of 48 and 18 are 1, 2, 3, and 6. 
 * The greatest among them is 6.
 * =====================================================================
 */

package numberprograms;

public class GCDofTwoNumbers {
	
	public static void main(String[] args) {
        int a = 48;
        int b = 18;

        GCDofTwoNumbers obj = new GCDofTwoNumbers();
        long result = obj.findGCD(a, b);

        System.out.println("Input: a = " + a + ", b = " + b);
        System.out.println("GCD: " + result);
    }
	
	public long findGCD(int a, int b) {
        long num1 = Math.abs((long) a);
        long num2 = Math.abs((long) b);

        while (num2 != 0) {
            long remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }

        return num1;
    }

}

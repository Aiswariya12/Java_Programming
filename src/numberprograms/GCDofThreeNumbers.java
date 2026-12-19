/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the Greatest Common 
 * Divisor (GCD) of three given integers using the Euclidean algorithm.
 * 
 * Example:
 * Input: a = 48, b = 18, c = 30
 * Output: 6
 * Explanation: GCD(48, 18) = 6, and GCD(6, 30) = 6.
 * =====================================================================
 */

package numberprograms;

public class GCDofThreeNumbers {
	
	public static void main(String[] args) {
        int a = 48;
        int b = 18;
        int c = 30;

        GCDofThreeNumbers obj = new GCDofThreeNumbers();
        long result = obj.findGCDOfThree(a, b, c);

        System.out.println("Input: a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("GCD: " + result);
    }
	
	public long findGCDOfThree(int a, int b, int c) {
        long gcdAB = findGCD(a, b);
        return findGCD(gcdAB, c);
    }
	
	private long findGCD(long a, long b) {
        long num1 = Math.abs(a);
        long num2 = Math.abs(b);

        while (num2 != 0) {
            long remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }

        return num1;
    }

}

/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the Least Common 
 * Multiple (LCM) of three given integers.
 * 
 * Example:
 * Input: a = 12, b = 18, c = 30
 * Output: 180
 * Explanation: LCM(12, 18) = 36, and LCM(36, 30) = 180.
 * =====================================================================
 */

package numberprograms;

public class LCMofThreeNumbers {

	public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int c = 30;

        LCMofThreeNumbers obj = new LCMofThreeNumbers();
        long result = obj.findLCMOfThree(a, b, c);

        System.out.println("Input: a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("LCM: " + result);
    }
	
	public long findLCMOfThree(int a, int b, int c) {
        long lcmAB = findLCMOfTwo(a, b);
        return findLCMOfTwo(lcmAB, c);
    }
	
	private long findLCMOfTwo(long a, long b) {
        if (a == 0 || b == 0) {
            return 0L; 
        }

        long num1 = Math.abs(a);
        long num2 = Math.abs(b);
        long gcd = findGCD(num1, num2);

        return (num1 / gcd) * num2;
    }
	
	private long findGCD(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}

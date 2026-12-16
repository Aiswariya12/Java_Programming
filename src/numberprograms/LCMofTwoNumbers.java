/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the Least Common 
 * Multiple (LCM) of two given integers.
 * 
 * Example:
 * Input: a = 12, b = 18
 * Output: 36
 * Explanation: The multiples of 12 are 12, 24, 36, ... and the multiples 
 * of 18 are 18, 36, ... The smallest common multiple is 36.
 * =====================================================================
 */

package numberprograms;

public class LCMofTwoNumbers {

	public static void main(String[] args) {
        int a = 12;
        int b = 18;

        LCMofTwoNumbers obj = new LCMofTwoNumbers();
        long result = obj.findLCM(a, b);

        System.out.println("Input: a = " + a + ", b = " + b);
        System.out.println("LCM: " + result);
    }
	
	public long findLCM(int a, int b) {
        if (a == 0 || b == 0) {
            return 0L; 
        }

        long num1 = Math.abs((long) a);
        long num2 = Math.abs((long) b);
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

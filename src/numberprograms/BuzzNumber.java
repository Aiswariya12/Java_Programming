/*
 * =====================================================================
 * Problem Statement: Write a Java program to check whether a given integer 
 * is a Buzz Number. (A Buzz Number is a number that is either divisible 
 * by 7 or ends with the digit 7.)
 * 
 * Example:
 * Input: num = 27
 * Output: true
 * Explanation: 27 ends with the digit 7 (27 % 10 == 7).
 * =====================================================================
 */

package numberprograms;

public class BuzzNumber {
	
	public static void main(String[] args) {
        int num = 27;

        BuzzNumber obj = new BuzzNumber();
        boolean result = obj.isBuzzNumber(num);

        System.out.println("Input: " + num);
        System.out.println("Output: " + result);
    }

	public boolean isBuzzNumber(int num) {
        return (num % 7 == 0) || (Math.abs(num) % 10 == 7);
    }
}

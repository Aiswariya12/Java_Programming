/*
 * =====================================================================
 * Problem Statement: Write a Java program to check whether a given integer 
 * is a Harshad Number (or Niven Number). (A Harshad Number is a positive 
 * integer that is divisible by the sum of its digits.)
 * 
 * Example:
 * Input: num = 18
 * Output: true
 * Explanation: Sum of digits = 1 + 8 = 9, and 18 is divisible by 9.
 * =====================================================================
 */

package numberprograms;

public class HarshadNumber {
	
	public static void main(String[] args) {
        int num = 18;

        HarshadNumber obj = new HarshadNumber();
        boolean result = obj.isHarshadNumber(num);

        System.out.println("Input: " + num);
        System.out.println("Output: " + result);
    }
	
	public boolean isHarshadNumber(int num) {
        if (num <= 0) {
            return false; 
        }

        int original = num;
        int sumOfDigits = 0;

        while (num > 0) {
            sumOfDigits += num % 10; 
            num /= 10;               
        }

        return original % sumOfDigits == 0;
    }

}


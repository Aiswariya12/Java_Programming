/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the largest digit in a 
 * given integer.
 * 
 * Example:
 * Input: num = 58294
 * Output: 9
 * Explanation: Among the digits 5, 8, 2, 9, and 4, the largest digit is 9.
 * =====================================================================
 */

package numberprograms;

public class LargestDigit {

	public static void main(String[] args) {
        int num = 58294;

        LargestDigit obj = new LargestDigit();
        int result = obj.findLargestDigit(num);

        System.out.println("Input: " + num);
        System.out.println("Largest Digit: " + result);
    }
	
	public int findLargestDigit(int num) {
        num = Math.abs(num);

        if (num == 0) {
            return 0;
        }

        int maxDigit = 0;

        while (num > 0) {
            int digit = num % 10; 
            if (digit > maxDigit) {
                maxDigit = digit;
            }
            if (maxDigit == 9) {
                break; 
            }
            num /= 10; 
        }

        return maxDigit;
    }
}

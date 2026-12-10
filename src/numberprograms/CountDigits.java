/*
 * =====================================================================
 * Problem Statement: Write a Java program to count the total number of 
 * digits in a given integer.
 * 
 * Example:
 * Input: num = 58294
 * Output: 5
 * Explanation: The integer 58294 consists of 5 digits.
 * =====================================================================
 */

package numberprograms;

public class CountDigits {
	
	public static void main(String[] args) {
        int num = 58294;

        CountDigits obj = new CountDigits();
        int result = obj.countDigits(num);

        System.out.println("Input: " + num);
        System.out.println("Total Digits: " + result);
    }
	
	public int countDigits(int num) {
        if (num == 0) {
            return 1; 
        }

        long value = Math.abs((long) num);
        int count = 0;

        while (value > 0) {
            count++;
            value /= 10;
        }

        return count;
    }
}

/*
 * =====================================================================
 * Problem Statement: Write a Java program to calculate the sum of all 
 * digits in a given integer.
 * 
 * Example:
 * Input: num = 58294
 * Output: 28
 * Explanation: 5 + 8 + 2 + 9 + 4 = 28.
 * =====================================================================
 */

package numberprograms;

public class SumOfDigits {
	
	public static void main(String[] args) {
        int num = 58294;

        SumOfDigits obj = new SumOfDigits();
        int result = obj.calculateSumOfDigits(num);

        System.out.println("Input: " + num);
        System.out.println("Sum of Digits: " + result);
    }
	
	public int calculateSumOfDigits(int num) {
        num = Math.abs(num);
        int sum = 0;

        while (num > 0) {
            sum += num % 10; 
            num /= 10;       
        }

        return sum;
    }

}

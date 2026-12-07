/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the second largest 
 * distinct digit in a given integer. (If there is no second largest 
 * distinct digit, return -1.)
 * 
 * Example:
 * Input: num = 58294
 * Output: 8
 * Explanation: The distinct digits are 5, 8, 2, 9, and 4. The largest is 9 
 * and the second largest is 8.
 * =====================================================================
 */

package numberprograms;

public class SecondLargestDigit {

	public static void main(String[] args) {
        int num = 58294;

        SecondLargestDigit obj = new SecondLargestDigit();
        int result = obj.findSecondLargestDigit(num);

        System.out.println("Input: " + num);
        System.out.println("Second Largest Digit: " + result);
    }
	
	public int findSecondLargestDigit(int num) {
        num = Math.abs(num);

        int largest = -1;
        int secondLargest = -1;

        while (num > 0) {
            int digit = num % 10; 

            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }

            num /= 10; 
        }

        return secondLargest;
    }
}

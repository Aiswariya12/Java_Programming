/*
 * =====================================================================
 * Problem Statement: Write a Java program to count the frequency (number 
 * of occurrences) of a specific target digit in a given integer.
 * 
 * Example:
 * Input: num = 582955, targetDigit = 5
 * Output: 3
 * Explanation: The digit 5 appears 3 times in 582955.
 * =====================================================================
 */

package numberprograms;

public class FrequencyofaDigit {
	
	public static void main(String[] args) {
        int num = 582955;
        int targetDigit = 5;

        FrequencyofaDigit obj = new FrequencyofaDigit();
        int result = obj.countDigitFrequency(num, targetDigit);

        System.out.println("Input: num = " + num + ", targetDigit = " + targetDigit);
        System.out.println("Frequency: " + result);
    }
	
	public int countDigitFrequency(int num, int targetDigit) {
        if (targetDigit < 0 || targetDigit > 9) {
            return -1; 
        }

        if (num == 0) {
            return targetDigit == 0 ? 1 : 0;
        }

        long value = Math.abs((long) num);
        int count = 0;

        while (value > 0) {
            long currentDigit = value % 10;
            if (currentDigit == targetDigit) {
                count++;
            }
            value /= 10; 
        }

        return count;
    }

}

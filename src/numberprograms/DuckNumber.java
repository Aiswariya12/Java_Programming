/*
 * =====================================================================
 * Problem Statement: Write a Java program to check whether a given integer 
 * is a Duck Number. (A Duck Number is a positive number which has zeroes 
 * present in it, provided there are no leading zeroes.)
 * 
 * Example:
 * Input: num = 1024
 * Output: true
 * Explanation: 1024 contains the digit 0 and does not start with 0.
 * =====================================================================
 */

package numberprograms;

public class DuckNumber {
	
	public static void main(String[] args) {
        int num = 1024;

        DuckNumber obj = new DuckNumber();
        boolean result = obj.isDuckNumber(num);

        System.out.println("Input: " + num);
        System.out.println("Output: " + result);
    }
	
	public boolean isDuckNumber(int num) {
        if (num <= 0) {
            return false; 
        }

        while (num > 0) {
            if (num % 10 == 0) {
                return true; 
            }
            num /= 10; 
        }

        return false;
    }

}

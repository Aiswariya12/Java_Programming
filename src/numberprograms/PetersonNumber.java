/*
 * =====================================================================
 * Problem Statement: Write a Java program to check whether a given integer 
 * is a Peterson Number. (A Peterson Number is a positive integer where the 
 * sum of factorials of each digit is equal to the original number.)
 * 
 * Example:
 * Input: num = 145
 * Output: true
 * Explanation: 1! + 4! + 5! = 1 + 24 + 120 = 145.
 * =====================================================================
 */

package numberprograms;

public class PetersonNumber {
	
	public static void main(String[] args) {
        int num = 145;

        PetersonNumber obj = new PetersonNumber();
        boolean result = obj.isPetersonNumber(num);

        System.out.println("Input: " + num);
        System.out.println("Output: " + result);
    }
	
	public boolean isPetersonNumber(int num) {
        if (num <= 0) {
            return false; 
        }

        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;    
            sum += factorial(digit); 
            num /= 10;               
        }

        return sum == original;
    }
	
	private int factorial(int digit) {
        int fact = 1;
        for (int i = 1; i <= digit; i++) {
            fact *= i;
        }
        return fact;
    }

}

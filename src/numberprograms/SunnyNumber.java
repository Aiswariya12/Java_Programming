/*
 * =====================================================================
 * Problem Statement: Write a Java program to check whether a given integer 
 * is a Sunny Number. (A Sunny Number is a positive integer N such that 
 * N + 1 is a perfect square.)
 * 
 * Example:
 * Input: num = 80
 * Output: true
 * Explanation: 80 + 1 = 81, which is a perfect square (9 * 9 = 81).
 * =====================================================================
 */

package numberprograms;

public class SunnyNumber {
	
	public static void main(String[] args) {
        int num = 80;

        SunnyNumber obj = new SunnyNumber();
        boolean result = obj.isSunnyNumber(num);

        System.out.println("Input: " + num);
        System.out.println("Output: " + result);
    }
	
	public boolean isSunnyNumber(int num) {
        if (num <= 0) {
            return false; 
        }

        long nextNumber = (long) num + 1;
        long sqrt = (long) Math.sqrt(nextNumber);

        return (sqrt * sqrt) == nextNumber;
    }

}

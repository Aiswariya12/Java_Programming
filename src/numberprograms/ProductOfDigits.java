/*
 * =====================================================================
 * Problem Statement: Write a Java program to calculate the product of all 
 * digits in a given integer.
 * 
 * Example:
 * Input: num = 58294
 * Output: 2880
 * Explanation: 5 * 8 * 2 * 9 * 4 = 2880.
 * =====================================================================
 */

package numberprograms;

public class ProductOfDigits {
	
	public static void main(String[] args) {
        int num = 58294;

        ProductOfDigits obj = new ProductOfDigits();
        long result = obj.calculateProductOfDigits(num);

        System.out.println("Input: " + num);
        System.out.println("Product of Digits: " + result);
    }
	
	public long calculateProductOfDigits(int num) {
        if (num == 0) {
            return 0L;
        }

        long value = Math.abs((long) num);
        long product = 1L;

        while (value > 0) {
            long digit = value % 10; 
            product *= digit;
            if (product == 0L) {
                break; 
            }
            value /= 10; 
        }

        return product;
    }

}

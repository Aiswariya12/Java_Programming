/*
 * =====================================================================
 * Problem Statement: Write a Java program to swap two integers without 
 * using a temporary variable, using the bitwise XOR (^) operator.
 * 
 * Example:
 * Input: a = 15, b = 27
 * Output: a = 27, b = 15
 * Explanation:
 *   a = a ^ b  (15 ^ 27)
 *   b = a ^ b  ((15 ^ 27) ^ 27 = 15)
 *   a = a ^ b  ((15 ^ 27) ^ 15 = 27)
 * =====================================================================
 */

package numberprograms;

public class SwapTwoNumbersUsingXOR {

	public static void main(String[] args) {
        int a = 15;
        int b = 27;

        System.out.println("Before Swap: a = " + a + ", b = " + b);

        SwapTwoNumbersUsingXOR obj = new SwapTwoNumbersUsingXOR();
        int[] swapped = obj.swapUsingXOR(a, b);

        System.out.println("After Swap:  a = " + swapped[0] + ", b = " + swapped[1]);
    }
	
	public int[] swapUsingXOR(int a, int b) {
        if (a != b) {
            a = a ^ b;
            b = a ^ b;
            a = a ^ b;
        }
        return new int[]{a, b};
    }
}

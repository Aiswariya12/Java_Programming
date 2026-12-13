/*
 * =====================================================================
 * Problem Statement: Write a Java program to compute the integer square 
 * root of a given non-negative integer without using built-in exponent 
 * or square root functions. (If the number is not a perfect square, 
 * return the floor value of its square root.)
 * 
 * Example:
 * Input: num = 36
 * Output: 6
 * Explanation: 6 * 6 = 36. (For num = 38, the floor square root is 6.)
 * =====================================================================
 */

package numberprograms;

public class SquareRoot {
	
	public static void main(String[] args) {
        int num = 36;

        SquareRoot obj = new SquareRoot();
        int result = obj.findSquareRoot(num);

        System.out.println("Input: " + num);
        System.out.println("Square Root: " + result);
    }
	
	public int findSquareRoot(int num) {
        if (num < 0) {
            return -1; 
        }
        if (num == 0 || num == 1) {
            return num;
        }

        int left = 1;
        int right = num / 2;
        int result = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid;

            if (square == num) {
                return mid; 
            } else if (square < num) {
                result = mid;   
                left = mid + 1; 
            } else {
                right = mid - 1; 
            }
        }

        return result;
    }

}


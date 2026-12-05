/*
 * =====================================================================
 * Problem Statement: Write a Java program to print all Armstrong Numbers 
 * within a given range [start, end]. (An Armstrong Number is a positive 
 * integer that is equal to the sum of its own digits each raised to the 
 * power of the number of digits.)
 * 
 * Example:
 * Input: start = 1, end = 500
 * Output: 1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407
 * Explanation: 153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153.
 * =====================================================================
 */

package numberprograms;

import java.util.ArrayList;
import java.util.List;

public class ArmstrongNumbersinaRange {
	
	public static void main(String[] args) {
        int start = 1;
        int end = 500;

        ArmstrongNumbersinaRange obj = new ArmstrongNumbersinaRange();
        List<Integer> result = obj.findArmstrongInRange(start, end);

        System.out.println("Range: [" + start + ", " + end + "]");
        System.out.println("Armstrong Numbers: " + result);
    }
	
	public List<Integer> findArmstrongInRange(int start, int end) {
        List<Integer> armstrongNumbers = new ArrayList<>();

        for (int i = start; i <= end; i++) {
            if (isArmstrong(i)) {
                armstrongNumbers.add(i);
            }
        }

        return armstrongNumbers;
    }
	
	public boolean isArmstrong(int num) {
        if (num <= 0) {
            return false; 
        }

        int original = num;
        int digits = 0;
        int temp = num;

        
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int sum = 0;
        temp = num;

    
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);
            temp /= 10;
        }

        return sum == original;
    }
	

}

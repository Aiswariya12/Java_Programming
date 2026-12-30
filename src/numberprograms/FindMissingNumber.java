/*
 * =====================================================================
 * Problem Statement: Write a Java program to find the missing number 
 * in an array containing n distinct integers taken from the range 
 * [1, n + 1] (or [0, n]).
 * 
 * Example:
 * Input: nums = {1, 2, 4, 5, 6}, n = 6
 * Output: 3
 * Explanation: The expected numbers are 1 through 6. Only 3 is missing.
 * =====================================================================
 */

package numberprograms;

import java.util.Arrays;

public class FindMissingNumber {
	
	public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};
        int n = 6;

        FindMissingNumber obj = new FindMissingNumber();
        int result = obj.findMissing(nums, n);

        System.out.println("Input Array: " + Arrays.toString(nums));
        System.out.println("Missing Number: " + result);
    }
	
	public int findMissing(int[] nums, int n) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }

        long expectedSum = ((long) n * (n + 1)) / 2;
        long actualSum = 0L;

        for (int num : nums) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

}

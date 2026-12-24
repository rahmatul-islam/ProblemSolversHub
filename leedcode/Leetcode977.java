
//! problem:977. Squares of a Sorted Array
//? solve:https://leetcode.com/problems/squares-of-a-sorted-array/description/

import java.util.Arrays;

public class Leetcode977 {
    public static void main(String[] args) {
        int[] nums = new int[] { -4, -1, 0, 3, 10 };
        Solution solution = new Solution();
        System.out.println(Arrays.toString(solution.sortedSquares(nums)));
    }

}

class Solution {
    public int[] sortedSquares(int[] nums) {

        int[] result = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int pos = nums.length - 1;

        while (left <= right) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[pos] = nums[left] * nums[left];
                left++;

            } else {
                result[pos] = nums[right] * nums[right];
                right--;

            }
            pos--;

        }
        return result;

    }
}
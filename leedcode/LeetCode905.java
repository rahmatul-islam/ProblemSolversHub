
//! 905. Sort Array By Parity

//? solve:https://leetcode.com/problems/sort-array-by-parity/description/

import java.util.Arrays;

public class LeetCode905 {
    public static void main(String[] args) {

        int[] nums = new int[] { 3, 1, 2, 4 };
        Solution solution = new Solution();
        int[] result = solution.sortArrayByParity(nums);

        System.out.println(Arrays.toString(result));

    }

}

class Solution {
    public int[] sortArrayByParity(int[] nums) {

        int i = 0;
        int j = nums.length - 1;
        while (i < j) {

            if (nums[i] % 2 == 0) {
                i++;

            } else if (nums[j] % 2 != 0) {
                j--;

            } else {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j--;
            }

        }
        return nums;

    }
}

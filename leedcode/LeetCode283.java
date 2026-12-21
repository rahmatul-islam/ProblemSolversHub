
//! solved:283. Move Zeroes
//? solution:https://leetcode.com/problems/move-zeroes/description/

public class LeetCode283 {
    public static void main(String[] args) {
        int[] nums = new int[] { 0, 1, 0, 3, 12 };
        Solution solution = new Solution();
        solution.moveZeroes(nums);
        ;
        for (int num : nums) {
            System.out.print(num + " ");

        }
    }

}

class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;

                slow++;

            }
        }
    }
}
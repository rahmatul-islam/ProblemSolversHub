
//! 1295. Find Numbers with Even Number of Digits
//? problem link: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

public class LeetCode1295 {
    public static void main(String[] args) {
        int[] nums = new int[]{555, 901, 482, 1771};

        Solution solution = new Solution();
        int result = solution.findNumbers(nums);

        System.out.println(result);
    }

}

class Solution {
    public int findNumbers(int[] nums) {
        int result = 0;
        for (int num : nums) {
            int count = 0;

            while (num > 0) {
                num = num / 10;

                count++;

            }
            if (count % 2 == 0) {
                result++;

            }

        }

        return result;

    }
}

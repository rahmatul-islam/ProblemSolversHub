//! Solved: LeetCode 485 - Max Consecutive Ones
//? Solution: https://github.com/rahmatul-islam/ProblemSolversHub/blob/main/leedcode/leedcode485.java


public class leedcode485 {
    public static void main(String[] args) {
    

   int[] nums = new int[]{1, 0, 1, 1, 0, 1};
    Solution solution=new Solution();
    int result=solution.findMaxConsecutiveOnes(nums);

    System.out.println(result);
    

} 
}
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
         int count =0;
         int maxcount =0;

         for(int i=0;i<nums.length;i++){
            if (nums[i]==1) {
                count++;
                maxcount=Math.max(count,maxcount);

            }else
                count=0;
         }
         return maxcount;


    }

}
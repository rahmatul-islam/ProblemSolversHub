import java.util.Arrays;

public class LeetCode1051 {
    public static void main(String[] args) {
        int[] heights = new int[]{1, 1, 4, 2, 1, 3};
        Solution solution=new Solution();
        int result=solution.heightChecker(heights);

        System.out.println(result);
    }

    

    
}
class Solution {
    public int heightChecker(int[] heights) {

        int [] expected=heights.clone();

        Arrays.sort(expected);

        int count=0;
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=expected[i]){
                count++;
            }
        }
        return count;
        
    }
}
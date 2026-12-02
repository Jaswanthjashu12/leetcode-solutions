// LeetCode: Final Array State After K Multiplication Operations I
// URL: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        for(int i=1;i<=k;i++)
        {
            int f=Integer.MAX_VALUE;
            for(int j=0;j<nums.length;j++)
            {
                if(nums[j]<f)
                {
                    f=nums[j];
                }
            }
            for(int j=0;j<nums.length;j++)
            {
               if(f==nums[j])
               {
                nums[j]=nums[j]*multiplier;
                break;
               }
            }
        }
        return nums;

        
    }
}

// LeetCode: Difference Between Element Sum and Digit Sum of an Array
// URL: https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }
        int sum1=0;
        for(int i=0;i<nums.length;i++)
        {
            while(nums[i]!=0)
            {
                int rem=nums[i]%10;
                sum1=sum1+rem;
                nums[i]/=10;
            }
        }
        return Math.abs(sum-sum1);
        
    }
}
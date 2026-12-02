// LeetCode: Find if Digit Game Can Be Won
// URL: https://leetcode.com/problems/find-if-digit-game-can-be-won/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum1=0,sum2=0;
        for(int i=0;i<nums.length;i++)
        {
           if(nums[i]<=9)
           {
            sum1+=nums[i];
           }
           else
           {
            sum2+=nums[i];
           }
        
        }
        if(sum2>sum1||sum1>sum2)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
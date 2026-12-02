// LeetCode: Minimum Operations to Make Array Sum Divisible by K
// URL: https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int minOperations(int[] nums, int k) {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
        }
        int x=sum%k;
        
     return x;
        
    }
}
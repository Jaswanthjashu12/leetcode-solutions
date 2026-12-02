// LeetCode: Running Sum of 1d Array
// URL: https://leetcode.com/problems/running-sum-of-1d-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] runningSum(int[] nums) {
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(i==0)
            {
               arr[i]=nums[i]+arr[0]; 
            }
            else
            
            arr[i]=nums[i]+arr[i-1];
        }
        return arr;
        
    }
}
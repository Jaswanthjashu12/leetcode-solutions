// LeetCode: Rotate Array
// URL: https://leetcode.com/problems/rotate-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int[] temp=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            temp[i]=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        {
            nums[(i+k)%n]=temp[i];
        }
        
    }
}
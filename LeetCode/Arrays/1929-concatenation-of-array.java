// LeetCode: Concatenation of Array
// URL: https://leetcode.com/problems/concatenation-of-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getConcatenation(int[] nums) {
        
        int arr[]=new int[nums.length*2];
        for(int i=0;i<nums.length;i++)
        {
           arr[i]=nums[i];
        }
        for(int i=nums.length;i<nums.length*2;i++)
        {
           arr[i]=arr[i-nums.length];
        }
        return arr;
    }
}
// LeetCode: Remove Duplicates from Sorted Array
// URL: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0;
        for(int right=1;right<nums.length;right++)
        {
            if(nums[left]!=nums[right])
            {
                nums[++left]=nums[right];
            }
        }
        return ++left;
        
    }
}
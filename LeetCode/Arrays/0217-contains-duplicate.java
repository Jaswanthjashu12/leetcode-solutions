// LeetCode: Contains Duplicate
// URL: https://leetcode.com/problems/contains-duplicate/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hi=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(hi.contains(nums[i]))
            {
                return true;
            }
            else
            {
                hi.add(nums[i]);
            }
        }
        return false;

        
    }
}
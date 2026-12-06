// LeetCode: Subarray Sum Equals K
// URL: https://leetcode.com/problems/subarray-sum-equals-k/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int subarraySum(int[] nums, int k) {
        int left=0;
        int sum=0;
        int count=0;
        for(int right=0;right<nums.length;right++)
        {
            sum+=nums[right];
            if(sum==k)
            {
            count++;
            
            left++;
            }
            while(sum>k&&left<right)
            {
                sum-=nums[left];
                left++;
            }
            
        }
        return count;
        
    }
}
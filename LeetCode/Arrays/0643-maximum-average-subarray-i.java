// LeetCode: Maximum Average Subarray I
// URL: https://leetcode.com/problems/maximum-average-subarray-i/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int ws=0;
        for(int i=0;i<k;i++)
        {
            ws+=nums[i];
            
        }
        double maxavg=(double)ws/k;
        for(int i=k;i<nums.length;i++)
        {
            ws=ws+nums[i]-nums[i-k];
            double avg=(double)ws/k;
            maxavg=Math.max(maxavg,avg);
        }
        return maxavg;
        
    }
}
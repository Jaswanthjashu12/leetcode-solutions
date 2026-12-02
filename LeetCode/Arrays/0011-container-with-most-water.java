// LeetCode: Container With Most Water
// URL: https://leetcode.com/problems/container-with-most-water/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int area=0,maxarea=0;
        while(left<right)
        {
            area=(right-left)*Math.min(height[left],height[right]);
            maxarea=Math.max(maxarea,area);
            if(height[left]<height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return maxarea;
        
    }
}
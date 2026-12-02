// LeetCode: Find Numbers with Even Number of Digits
// URL: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            while(nums[i]!=0)
            {
                nums[i]=nums[i]/10;
                count++;
            }
            if(count%2==0)
            {
                max++;
            }
            count=0;
        }
        return max;
        
    }
}
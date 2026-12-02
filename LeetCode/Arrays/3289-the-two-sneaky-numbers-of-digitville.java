// LeetCode: The Two Sneaky Numbers of Digitville
// URL: https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] h = new int[2];
        int e = 0;

        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {   // j++ instead of i++
                if(nums[i] == nums[j]) {
                    h[e++] = nums[i];
                    break; // avoid adding same number again
                }
            }
            if(e == 2) break; // stop when two numbers are found
        }

        return h;
    }
}
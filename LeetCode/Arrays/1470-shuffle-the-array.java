// LeetCode: Shuffle the Array
// URL: https://leetcode.com/problems/shuffle-the-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr = new int[nums.length];

        int j = 0;
        for (int i = 0; i < n; i++) {
            arr[j++] = nums[i];
            arr[j++] = nums[i + n];
        }

        return arr;
    }
}
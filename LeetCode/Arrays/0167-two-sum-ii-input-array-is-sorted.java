// LeetCode: Two Sum II - Input Array Is Sorted
// URL: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] twoSum(int[] num, int t) {
        int left = 0;
        int right = num.length - 1;

        while (left < right) {
            int sum = num[left] + num[right];

            if (sum == t) {
                return new int[] {left + 1, right + 1};
            }
            else if (sum > t) {
                right--;
            }
            else {
                left++;
            }
        }

        return new int[] {};
    }
}
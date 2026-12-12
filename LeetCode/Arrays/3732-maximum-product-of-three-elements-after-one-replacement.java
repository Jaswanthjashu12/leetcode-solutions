// LeetCode: Maximum Product of Three Elements After One Replacement
// URL: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public long maxProduct(int[] nums) {
        long first = 0, second = 0;
        for (int x : nums) {
            long v = Math.abs((long)x);
            if (v > first) {
                second = first;
                first = v;
            } else if (v > second) {
                second = v;
            }
        }
        return first * second * 100000L;
    }
}
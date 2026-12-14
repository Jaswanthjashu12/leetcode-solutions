// LeetCode: Sign of the Product of an Array
// URL: https://leetcode.com/problems/sign-of-the-product-of-an-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int arraySign(int[] nums) {
        int sign = 1;
        
        for (int num : nums) {
            if (num == 0) {
                return 0;
            }
            if (num < 0) {
                sign = -sign;
            }
        }
        
        return sign;
    }
}

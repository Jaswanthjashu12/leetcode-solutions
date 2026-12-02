// LeetCode: Power of Two
// URL: https://leetcode.com/problems/power-of-two/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPowerOfTwo(int n) {
        while (n > 1) {
            if (n % 2 != 0) {
                return false;
            }

            n = n / 2;
        }

        return n == 1;
        
    }
}
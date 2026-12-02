// LeetCode: Count Commas in Range II
// URL: https://leetcode.com/problems/count-commas-in-range-ii/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public long countCommas(long n) {
        long x = 1000, res = 0;
        while (x <= n) {
            res += n - x + 1;
            x *= 1000;
        }
        return res;
        
    }
}
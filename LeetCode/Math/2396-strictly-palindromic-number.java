// LeetCode: Strictly Palindromic Number
// URL: https://leetcode.com/problems/strictly-palindromic-number/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public boolean isStrictlyPalindromic(int n) {

        for (int base = 2; base <= n - 2; base++) {

            String s = "";
            int num = n;

            while (num > 0) {
                s = (num % base) + s;
                num /= base;
            }

            String rev = new StringBuilder(s).reverse().toString();

            if (!s.equals(rev)) {
                return false;
            }
        }

        return true;
    }
}
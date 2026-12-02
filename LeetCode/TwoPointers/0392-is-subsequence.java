// LeetCode: Is Subsequence
// URL: https://leetcode.com/problems/is-subsequence/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isSubsequence(String s, String t) {
        int left = 0;
int right = 0;

while (left < s.length() && right < t.length()) {

    if (s.charAt(left) == t.charAt(right)) {
        left++;
    }

    right++;
}

return left == s.length();
    }
}
// LeetCode: Length of Last Word
// URL: https://leetcode.com/problems/length-of-last-word/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();

        int n = s.length();
        int i = n - 1;
        int j = n - 1;

        while (i >= 0 && s.charAt(i) != ' ') {
            i--;
        }

        return j - i;
        
    }
}
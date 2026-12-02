// LeetCode: Reverse String
// URL: https://leetcode.com/problems/reverse-string/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public void reverseString(char[] s) {
        int left=0;
        int right=s.length-1;
        while(left<right)
        {
            char a=s[left];
            s[left]=s[right];
            s[right]=a;
            left++;
            right--;
        }

        
    }
}
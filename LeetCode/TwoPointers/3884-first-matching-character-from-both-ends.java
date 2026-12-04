// LeetCode: First Matching Character From Both Ends
// URL: https://leetcode.com/problems/first-matching-character-from-both-ends/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int right=s.length()-1;;
        int left=0;
        while(left<=right)
        {
            if(s.charAt(left)==s.charAt(right))
            {
                return left;
            }
            else
            {
                left++;
                right--;
            }
        }
        return -1;

        
    }
}
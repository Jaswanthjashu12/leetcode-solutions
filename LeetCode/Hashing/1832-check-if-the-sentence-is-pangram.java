// LeetCode: Check if the Sentence Is Pangram
// URL: https://leetcode.com/problems/check-if-the-sentence-is-pangram/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26)
        {
            return false;
        }
        for(int ch='a';ch<='z';ch++)
        {
            if(sentence.indexOf(ch)<0)
            {
                return false;
            }
        }
        return true;
    }
}
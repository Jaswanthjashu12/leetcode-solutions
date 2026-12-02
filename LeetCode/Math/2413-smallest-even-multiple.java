// LeetCode: Smallest Even Multiple
// URL: https://leetcode.com/problems/smallest-even-multiple/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int smallestEvenMultiple(int n) {
        if(n%2!=0)
        {
            return n*2;
        }
        else
        {
            return n;
        }
    }
}
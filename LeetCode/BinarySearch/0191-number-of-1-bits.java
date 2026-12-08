// LeetCode: Number of 1 Bits
// URL: https://leetcode.com/problems/number-of-1-bits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int hammingWeight(int n) {
        int count=0;
        while(n!=0)
        {
           int rem=n%2;
           n=n/2;
           if(rem==1)
           {
            count++;
           }

        }
        return count;
        
    }
}
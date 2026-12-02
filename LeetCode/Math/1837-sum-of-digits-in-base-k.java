// LeetCode: Sum of Digits in Base K
// URL: https://leetcode.com/problems/sum-of-digits-in-base-k/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int sumBase(int n, int k) {
        int sum=0;
        while(n>0)
        {
            int rem=n%k;
            sum=sum+rem;
            n=(n-rem)/k;
        }
        return sum;

        
    }
}
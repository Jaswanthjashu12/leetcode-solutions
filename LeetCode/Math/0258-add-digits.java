// LeetCode: Add Digits
// URL: https://leetcode.com/problems/add-digits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int addDigits(int n) {
        
        
        while(n>9)
        {
            int sum=0;
            while(n!=0)
            {
            int rem=n%10;
            sum+=rem;
            n=n/10;
            }
            n=sum;
        }
        return n;
        
    }
}
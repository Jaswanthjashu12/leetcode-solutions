// LeetCode: Divisible and Non-divisible Sums Difference
// URL: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int differenceOfSums(int n, int m) {
        int sum1=0;
        int sum2=0;
        for(int i=1;i<=n;i++)
        {
           if(i%m==0)
           {
            sum1+=i;
           }
           else
           {
            sum2+=i;
           }
        }
        int di=sum2-sum1;
        return di;
        
    }
}
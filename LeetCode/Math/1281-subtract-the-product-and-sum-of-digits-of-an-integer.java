// LeetCode: Subtract the Product and Sum of Digits of an Integer
// URL: https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int mul=1;
        int rem=0;
        while(n!=0)
        {
            rem=n%10;
            sum+=rem;
            mul*=rem;
            n=n/10;

        }
        return mul-sum;
    }
}
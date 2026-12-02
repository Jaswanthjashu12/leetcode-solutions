// LeetCode: Mirror Distance of an Integer
// URL: https://leetcode.com/problems/mirror-distance-of-an-integer/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int mirrorDistance(int n) {
        int z=n;
        int sum=0;
        while(z!=0)
        {
            int rem=z%10;
            sum=sum*10+rem;
            z=z/10;
        }
        if(sum>n)
        {
            return sum-n;
        }
        else
        {
            return n-sum;
        }
    }
}
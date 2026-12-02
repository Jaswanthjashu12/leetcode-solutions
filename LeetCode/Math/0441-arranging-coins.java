// LeetCode: Arranging Coins
// URL: https://leetcode.com/problems/arranging-coins/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int arrangeCoins(int n) {
        int count=0;
        for(int i=1;i<=n;i++)
        {
            if(i<=n)
            {
                count++;
                n=n-i;
            }
        }
        return count;
        
    }
}
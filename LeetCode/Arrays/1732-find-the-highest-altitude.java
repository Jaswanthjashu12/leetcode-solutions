// LeetCode: Find the Highest Altitude
// URL: https://leetcode.com/problems/find-the-highest-altitude/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int[] prefix=new int[n+1];
        prefix[0]=0;
        prefix[1]=gain[0];
        for(int i=2;i<n+1;i++)
        {
            prefix[i]=prefix[i-1]+gain[i-1];
        }    
        int max=0;
        for(int i=0;i<n+1;i++)
        {
            max=Math.max(max,prefix[i]);
        }    
        return max;
    }
}
// LeetCode: Two Furthest Houses With Different Colors
// URL: https://leetcode.com/problems/two-furthest-houses-with-different-colors/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maxDistance(int[] colors) {
        int i=0,l=0;
        int j=colors.length-1;
        int k=colors.length-1;
        int z,f;
        while(colors[i]==colors[j])
        {
            j--;
        }
        while(colors[l]==colors[k])
        {
            l++;
        }
        z=Math.abs(Math.max(j-i,k-l));
        return z;


        
    }
}
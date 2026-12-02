// LeetCode: Matrix Diagonal Sum
// URL: https://leetcode.com/problems/matrix-diagonal-sum/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int n=mat.length;
        for(int i=0;i<n;i++)
        {
            sum+=mat[i][i];
        }
        for(int i=0;i<n;i++)
        {
            sum+=mat[i][n-i-1];
        }
        if(n%2!=0)
        {
            sum-=mat[n/2][n/2];
        }
        return sum;
    }
}
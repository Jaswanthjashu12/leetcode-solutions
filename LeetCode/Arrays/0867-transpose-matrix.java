// LeetCode: Transpose Matrix
// URL: https://leetcode.com/problems/transpose-matrix/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[][] transpose(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] hi = new int[m][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                hi[j][i] = matrix[i][j];
            }
        }

        return hi;
    }
}
// LeetCode: Spiral Matrix II
// URL: https://leetcode.com/problems/spiral-matrix-ii/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[][] generateMatrix(int n) {

        int[][] matrix = new int[n][n];

        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;

        int total = n * n, count = 0;
        int value = 1;

        while (count < total) {

            
            for (int i = left; i <= right && count < total; i++) {
                matrix[top][i] = value++;
                count++;
            }
            top++;

           
            for (int i = top; i <= bottom && count < total; i++) {
                matrix[i][right] = value++;
                count++;
            }
            right--;

            
            for (int i = right; i >= left && count < total; i--) {
                matrix[bottom][i] = value++;
                count++;
            }
            bottom--;

            
            for (int i = bottom; i >= top && count < total; i--) {
                matrix[i][left] = value++;
                count++;
            }
            left++;
        }

        return matrix;
    }
}
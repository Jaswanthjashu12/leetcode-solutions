// LeetCode: Spiral Matrix
// URL: https://leetcode.com/problems/spiral-matrix/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> hi = new ArrayList<Integer>();
        int n=matrix.length,m=matrix[0].length;
        int top=0,bottom=n-1,left=0,right=m-1;
        int total=m*n,count=0;
        while(count<total)
        {
            for(int i=left;i<=right&&count<total;i++)
            {
                count++;
                hi.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bottom&&count<total;i++)
            {
                count++;
                hi.add(matrix[i][right]);
            }
            right--;
            for(int i=right;i>=left&&count<total;i--)
            {
                count++;
                hi.add(matrix[bottom][i]);
            }
            bottom--;
            for(int i=bottom;i>=top&&count<total;i--)
            {
                count++;
                hi.add(matrix[i][left]);
            }
            left++;
        }
        return hi;
    }
}
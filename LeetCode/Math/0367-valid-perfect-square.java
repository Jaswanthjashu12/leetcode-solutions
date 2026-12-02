// LeetCode: Valid Perfect Square
// URL: https://leetcode.com/problems/valid-perfect-square/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPerfectSquare(int num) {
        int left=0;
        int right=num;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            long mi=(long)mid*mid;
            if(mi==num)
            {
                return true;
            }
            else if(mi>num)
            {
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }
        }
        return false;
        
    }
}
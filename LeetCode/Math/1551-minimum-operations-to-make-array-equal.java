// LeetCode: Minimum Operations to Make Array Equal
// URL: https://leetcode.com/problems/minimum-operations-to-make-array-equal/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int minOperations(int n) {
        int[] arr=new int[n];
        int count=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=(2*i)+1;
        }
        
        int rem=0;
           for(int i=0;i<n/2;i++)
           {
                rem=rem+(n-arr[i]);
           }
           return rem;
        
    }
}
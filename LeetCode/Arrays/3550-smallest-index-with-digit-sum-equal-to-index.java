// LeetCode: Smallest Index With Digit Sum Equal to Index
// URL: https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int smallestIndex(int[] arr) {
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            while(arr[i]!=0)
            {
                int rem=arr[i]%10;
                sum+=rem;
                arr[i]=arr[i]/10;
            }
            if(sum==i)
            {
                return i;
            }
        }
        return -1;
        
    }
}
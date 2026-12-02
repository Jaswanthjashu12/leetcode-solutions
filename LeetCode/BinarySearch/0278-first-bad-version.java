// LeetCode: First Bad Version
// URL: https://leetcode.com/problems/first-bad-version/
// Difficulty: Easy
// Synced by CodeSync AI
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=0;
        int right=n;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            if(isBadVersion(mid))
            {
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }



        }
        return left;
        
    }
}
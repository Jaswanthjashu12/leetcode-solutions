// LeetCode: Peak Index in a Mountain Array
// URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] > arr[mid + 1]) {
                
                high = mid;
            } else {
               
                low = mid + 1;
            }
        }

        return low;
    }
}
// LeetCode: Remove Element
// URL: https://leetcode.com/problems/remove-element/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int removeElement(int[] arr, int val) {
        int left=0;
        int count=0;
        for(int right=0;right<arr.length;right++)
        {
            if(arr[right]!=val)
            {
                int temp=arr[left];
                arr[left]=arr[right];
                left++;
                count++;
            }


        }
        return count;
        
    }
}
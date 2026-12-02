// LeetCode: Move Zeroes
// URL: https://leetcode.com/problems/move-zeroes/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public void moveZeroes(int[] arr) {
        int[] result=new int[arr.length];
        int index=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                result[index]=arr[i];
                index++;
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=result[i];
        }

        
    }
}
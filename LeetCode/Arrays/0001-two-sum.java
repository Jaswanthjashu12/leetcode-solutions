// LeetCode: Two Sum
// URL: https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] twoSum(int[] arr, int target) {
        int[] ar2=new int[2];
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {
            int need=target-arr[i];
            if(set.contains(need))
            {
               ar2[0]=search(arr,need);
               ar2[1]=i;
            }
            set.add(arr[i]);
        }
        return ar2;
    }
    public int search(int[] arr,int need)
    {
        
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==need)
            {
                return i;
            }
        }
        return -1;
    }

}
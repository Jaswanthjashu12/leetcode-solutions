// LeetCode: Replace Elements in an Array
// URL: https://leetcode.com/problems/replace-elements-in-an-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hi=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hi.put(nums[i],i);
        }
        for(int j=0;j<operations.length;j++)
        {
           int old=operations[j][0];
           int ne=operations[j][1];
            int index=hi.get(old);
            nums[index]=ne;
            hi.remove(old);
            hi.put(ne,index);
        }
        return nums;
    }
}
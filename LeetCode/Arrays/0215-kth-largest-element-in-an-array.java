// LeetCode: Kth Largest Element in an Array
// URL: https://leetcode.com/problems/kth-largest-element-in-an-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int n=arr.length;
        for(int temp:arr)
            {
                pq.add(temp);
            }
        for(int x=1;x<n-k+1;x++)
            {
                pq.poll();
            }
        
    
    return pq.peek();
        
    }
}
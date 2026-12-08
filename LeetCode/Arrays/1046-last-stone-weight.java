// LeetCode: Last Stone Weight
// URL: https://leetcode.com/problems/last-stone-weight/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int lastStoneWeight(int[] stones) {
    PriorityQueue<Integer> pq =new PriorityQueue<>(Collections.reverseOrder());
        for(int temp:stones)
        {
            pq.add(temp);
        }
        while(pq.size()>1)
        {
            int x=pq.poll();
            int y=pq.poll();
            pq.add(x-y);
        }
        return pq.peek();
        
        
    }
}
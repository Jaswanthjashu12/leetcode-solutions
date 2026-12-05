// LeetCode: Maximum Twin Sum of a Linked List
// URL: https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/
// Difficulty: Medium
// Synced by CodeSync AI
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ArrayList<Integer> h1=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null)
        {
            h1.add(temp.val);
            temp=temp.next;
        }
        int sum=0;
        int max=0;
        int left=0;
        int right=h1.size()-1;
        while(left<right)
        {
            sum=h1.get(left)+h1.get(right);
            max=Math.max(sum,max);
            left++;
            right--;

        }
        return max;


        
    }
}
// LeetCode: Reverse Linked List
// URL: https://leetcode.com/problems/reverse-linked-list/
// Difficulty: Easy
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
    public ListNode reverseList(ListNode head) {
        ListNode prev=null;
        ListNode current=head;
        while(current!=null)
        {
            ListNode n1=current.next;
            current.next=prev;
            prev=current;
            current=n1;
        }
        return prev;
        
    }
}
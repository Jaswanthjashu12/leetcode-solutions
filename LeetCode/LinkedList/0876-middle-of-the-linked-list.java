// LeetCode: Middle of the Linked List
// URL: https://leetcode.com/problems/middle-of-the-linked-list/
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
    public ListNode middleNode(ListNode head) {
        ListNode current=head;
        
        int count=0;
        int m=0;
        while(current!=null)
        {
            count++;
            current = current.next;
        }
        current=head;
        m=(count/2);
        while(m!=0)
        {
            current=current.next;
            m--;
        }
        return current;

        

        
    }
}
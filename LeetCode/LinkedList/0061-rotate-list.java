// LeetCode: Rotate List
// URL: https://leetcode.com/problems/rotate-list/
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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        ListNode current = head;

        while (current.next != null) {
            current = current.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        current.next = head;

        int steps = length - k;
        ListNode newTail = current;

        for (int i = 0; i < steps; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
        

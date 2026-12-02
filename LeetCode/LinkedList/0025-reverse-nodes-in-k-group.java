// LeetCode: Reverse Nodes in k-Group
// URL: https://leetcode.com/problems/reverse-nodes-in-k-group/
// Difficulty: Hard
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
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode current = head;
        int count = 0;

        while (current != null && count < k) {
            current = current.next;
            count++;
        }

        if (count < k) {
            return head;
        }

        current = head;
        ListNode prev = null;

        for (int i = 0; i < k; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head.next = reverseKGroup(current, k);

        return prev;
    }
}
        

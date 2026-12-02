// LeetCode: Reverse Linked List II
// URL: https://leetcode.com/problems/reverse-linked-list-ii/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (head == null || left == right) {
            return head;
        }

        ListNode current = head;
        ListNode prev = null;
        ListNode rev = head;

        for (int i = 1; i < left - 1; i++) {
            rev = rev.next;
        }

        if (left == 1) {
            current = head;
        } else {
            current = rev.next;
        }

        ListNode tail = current;

        for (int i = left; i <= right; i++) {
            ListNode nex = current.next;
            current.next = prev;
            prev = current;
            current = nex;
        }

        if (left == 1) {
            head = prev;
        } else {
            rev.next = prev;
        }

        tail.next = current;

        return head;
    }
}
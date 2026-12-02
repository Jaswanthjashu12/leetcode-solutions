// LeetCode: Palindrome Linked List
// URL: https://leetcode.com/problems/palindrome-linked-list/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        ListNode check = head;
        ListNode fast = head;

        
        while (fast.next != null && fast.next.next != null) {
            check = check.next;
            fast = fast.next.next;
        }

        
        ListNode current = check.next;
        ListNode prev = null;

        while (current != null) {
            ListNode temp = current.next;
            current.next = prev;
            prev = current;
            current = temp;
        }

        
        check = head;
        while (prev != null) {
            if (check.val != prev.val) {
                return false;
            }
            check = check.next;
            prev = prev.next;
        }

        return true;
    }
}
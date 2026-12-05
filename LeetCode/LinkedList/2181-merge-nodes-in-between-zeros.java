// LeetCode: Merge Nodes in Between Zeros
// URL: https://leetcode.com/problems/merge-nodes-in-between-zeros/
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
    public ListNode mergeNodes(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        ListNode current = head.next;

        int sum = 0;

        while(current != null)
        {
            if(current.val == 0)
            {
                ListNode hi = new ListNode(sum);

                temp.next = hi;
                temp = hi;

                sum = 0;
            }
            else
            {
                sum += current.val;
            }

            current = current.next;
        }

        return dummy.next;
    }
}

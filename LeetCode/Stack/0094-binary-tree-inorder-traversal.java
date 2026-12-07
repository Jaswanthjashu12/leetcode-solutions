// LeetCode: Binary Tree Inorder Traversal
// URL: https://leetcode.com/problems/binary-tree-inorder-traversal/
// Difficulty: Easy
// Synced by CodeSync AI
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        ArrayList<Integer> hi = new ArrayList<>();

        if (root != null) {
            hi.addAll(inorderTraversal(root.left));

            hi.add(root.val);

            hi.addAll(inorderTraversal(root.right));
        }

        return hi;
    }
}
// LeetCode: Binary Tree Preorder Traversal
// URL: https://leetcode.com/problems/binary-tree-preorder-traversal/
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
    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> hi=new ArrayList<>();
        if(root!=null)
        {
            hi.add(root.val);
            hi.addAll(preorderTraversal(root.left));
            hi.addAll(preorderTraversal(root.right));

        }
        return hi;
        
    }
}
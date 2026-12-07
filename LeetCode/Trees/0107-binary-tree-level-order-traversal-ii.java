// LeetCode: Binary Tree Level Order Traversal II
// URL: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
// Difficulty: Medium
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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> hi=new ArrayList<>();
        List<List<Integer>> hi1=new ArrayList<>();
        if(root==null)
        {
            return hi;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int size=q.size();
            List<Integer> hii=new ArrayList<>();
            for(int i=0;i<size;i++)
            {
                TreeNode current=q.poll();
                hii.add(current.val);
                if(current.left!=null)
                {
                    q.add(current.left);
                }
                if(current.right!=null)
                {
                    q.add(current.right);
                }
            } 
            hi.add(hii);
            
            for(int i=hi.size()-1;i>=0;i--)
            {
                hi1.add(hi.get(i));
            }
        }
        return hi1;
        
    }
}
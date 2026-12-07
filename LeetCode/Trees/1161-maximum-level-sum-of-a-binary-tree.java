// LeetCode: Maximum Level Sum of a Binary Tree
// URL: https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/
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
    public int maxLevelSum(TreeNode root) {
        List<List<Integer>> hi=new ArrayList<>();
        
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int max=0;
        while(!q.isEmpty())
        {
            int sum=0;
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
            for(int i=0;i<hii.size();i++)
            {
                sum+=hii.get(i);
            }
            max=Math.max(sum,max);
            hi.add(hii);
        }
        return max;
        
    }
}
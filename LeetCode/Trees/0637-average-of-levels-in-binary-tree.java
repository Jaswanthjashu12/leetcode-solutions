// LeetCode: Average of Levels in Binary Tree
// URL: https://leetcode.com/problems/average-of-levels-in-binary-tree/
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
    public List<Double> averageOfLevels(TreeNode root) {
         
         List<Double> jas=new ArrayList<>();
        if(root==null)
        {
            return jas;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int sum=0;
            double avg=0;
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
           avg=sum/hii.size();
           jas.add(avg);
        }
        return jas;
        
    }
}
// LeetCode: Minimum Add to Make Parentheses Valid
// URL: https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Integer> hi=new Stack<>();
        char[] ar=s.toCharArray();
        int open=0,minstd=0;
        for(int i=0;i<ar.length;i++)
        {
            if(ar[i]=='(')
            {
                open++;
            }
            else
            if(open>0){
                 open--;
                }
            else
            {
                minstd++;
            }
        } 
        return open+minstd;
        
    }
}
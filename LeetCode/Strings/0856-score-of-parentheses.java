// LeetCode: Score of Parentheses
// URL: https://leetcode.com/problems/score-of-parentheses/
// Difficulty: Medium
// Synced by CodeSync AI
import java.util.Stack;

class Solution {
    public int scoreOfParentheses(String s) {

        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                st.push(0);
            } 
            else {
                int inside = st.pop();

                int score;

                if (inside == 0) {
                    score = 1;
                } 
                else {
                    score = 2 * inside;
                }

                st.push(st.pop() + score);
            }
        }

        return st.pop();
    }
}
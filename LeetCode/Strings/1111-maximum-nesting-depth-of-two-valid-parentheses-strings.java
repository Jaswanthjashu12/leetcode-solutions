// LeetCode: Maximum Nesting Depth of Two Valid Parentheses Strings
// URL: https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] maxDepthAfterSplit(String s) {

        char[] arr = s.toCharArray();
        int[] num = new int[arr.length];

        int top = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == '(') {
                num[i] = top % 2;
                top++;
            }

            if (arr[i] == ')') {
                top--;
                num[i] = top % 2;
            }
        }

        return num;
    }
}
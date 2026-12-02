// LeetCode: Valid Parentheses
// URL: https://leetcode.com/problems/valid-parentheses/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isValid(String s) {
        

        Stack<Character> v = new Stack<>();

        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            char ch = arr[i];

           
            if (ch == '(' || ch == '[' || ch == '{') {
                v.push(ch);
            }

           
            else {

                if (v.isEmpty()) {
                    return false;
                }

                char top = v.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {

                    return false;
                }
            }
        }

        return v.isEmpty();
    }
}
        

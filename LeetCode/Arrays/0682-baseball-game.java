// LeetCode: Baseball Game
// URL: https://leetcode.com/problems/baseball-game/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int calPoints(String[] operations) {
        
        Stack<Integer> stack = new Stack<>();

for (int i = 0; i < operations.length; i++) {

    String s = operations[i];

    if (s.equals("C")) {
        stack.pop();

    } else if (s.equals("D")) {
        int val = stack.peek();
        stack.push(val * 2);

    } else if (s.equals("+")) {
        int top = stack.pop();
        int newTop = top + stack.peek();

        stack.push(top);
        stack.push(newTop);

    } else {
        stack.push(Integer.valueOf(s));
    }
}

int sum = 0;

for (int score : stack) {
    sum += score;
}

return sum;
    }
}
// LeetCode: Final Value of Variable After Performing Operations
// URL: https://leetcode.com/problems/final-value-of-variable-after-performing-operations/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int result = 0;

        for (String op : operations) {
            if (op.equals("++X") || op.equals("X++")) {
                result++;
            } else {
                result--;
            }
        }

        return result;
    }
}
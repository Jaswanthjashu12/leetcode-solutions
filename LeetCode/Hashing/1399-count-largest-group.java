// LeetCode: Count Largest Group
// URL: https://leetcode.com/problems/count-largest-group/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int countLargestGroup(int n) {
        int[] count = new int[37]; 
        // Max digit sum for 9999 is 36

        for (int i = 1; i <= n; i++) {
            int num = i;
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            count[sum]++;
        }

        int max = 0;
        for (int c : count) {
            max = Math.max(max, c);
        }

        int result = 0;
        for (int c : count) {
            if (c == max) {
                result++;
            }
        }

        return result;
    }
}
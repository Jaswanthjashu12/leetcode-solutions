// LeetCode: Four Divisors
// URL: https://leetcode.com/problems/four-divisors/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int sumFourDivisors(int[] nums) {
        int total = 0;

        for (int n : nums) {
            int count = 0;
            int sum = 0;

            for (int d = 1; d * d <= n; d++) {
                if (n % d == 0) {
                    count++;
                    sum += d;

                    int other = n / d;
                    if (other != d) {
                        count++;
                        sum += other;
                    }
                }

                if (count > 4) {
                    break;
                }
            }

            if (count == 4) {
                total += sum;
            }
        }

        return total;
    }
}
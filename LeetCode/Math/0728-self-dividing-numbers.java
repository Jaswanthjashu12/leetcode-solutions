// LeetCode: Self Dividing Numbers
// URL: https://leetcode.com/problems/self-dividing-numbers/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<>();

        for (int i = left; i <= right; i++) {
            int temp = i;
            int num = i;

            while (num > 0) {
                int rem = num % 10;

                if (rem == 0 || temp % rem != 0) {
                    break;   // not self dividing
                }

                num /= 10;
            }

            // if all digits checked successfully
            if (num == 0) {
                result.add(i);
            }
        }

        return result;
    }
}
// LeetCode: Separate the Digits in an Array
// URL: https://leetcode.com/problems/separate-the-digits-in-an-array/
// Difficulty: Easy
// Synced by CodeSync AI
import java.util.*;

class Solution {
    public int[] separateDigits(int[] nums) {
        ArrayList<Integer> hi = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int rev = 0;
            int num = nums[i];

            while (num != 0) {
                int rem = num % 10;
                rev = rev * 10 + rem;
                num /= 10;
            }

            int digits = 0;
            int temp = nums[i];

            while (temp != 0) {
                digits++;
                temp /= 10;
            }

            for (int j = 0; j < digits; j++) {
                hi.add(rev % 10);
                rev /= 10;
            }
        }

        int[] ans = new int[hi.size()];

        for (int i = 0; i < hi.size(); i++) {
            ans[i] = hi.get(i);
        }

        return ans;
    }
}
// LeetCode: Alternating Digit Sum
// URL: https://leetcode.com/problems/alternating-digit-sum/
// Difficulty: Easy
// Synced by CodeSync AI

class Solution {
    public int alternateDigitSum(int n) {

        int temp = n;
        int count = 0;

        while(temp != 0) {
            count++;
            temp = temp / 10;
        }

        int sign = 1;
        int sum = 0;

        while(n != 0) {

            int rem = n % 10;
            n = n / 10;

            if(count % 2 == 0) {
                if(sign % 2 == 0)
                    sum += rem;
                else
                    sum -= rem;
            }
            else {
                if(sign % 2 == 0)
                    sum -= rem;
                else
                    sum += rem;
            }

            sign++;
        }

        return sum;
    }
}

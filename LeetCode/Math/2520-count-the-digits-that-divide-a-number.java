// LeetCode: Count the Digits That Divide a Number
// URL: https://leetcode.com/problems/count-the-digits-that-divide-a-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int countDigits(int num) {
        int count=0;
        int temp=num;
        while(num!=0)
        {
            int rem=num%10;
            if(temp%rem==0)
            {
                count++;
            }
            num=num/10;
        }
        return count;
        
    }
}
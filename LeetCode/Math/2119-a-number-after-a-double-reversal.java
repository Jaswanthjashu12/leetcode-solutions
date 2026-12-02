// LeetCode: A Number After a Double Reversal
// URL: https://leetcode.com/problems/a-number-after-a-double-reversal/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isSameAfterReversals(int num) {
        int temp1=num;
        int sum1=0;
        int sum2=0;
        while(temp1!=0)
        {
            int rem=temp1%10;
            sum1=sum1*10+rem;
            temp1=temp1/10;
            
        }
        int temp2=sum1;
        while(temp2!=0)
        {
            int rem=temp2%10;
            sum2=sum2*10+rem;
            temp2=temp2/10;
        }
        if(sum2==num)
        {
            return true;
        }
        return false;
        
    }
}
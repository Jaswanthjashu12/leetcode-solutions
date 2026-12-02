// LeetCode: Prime Number of Set Bits in Binary Representation
// URL: https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int countPrimeSetBits(int left, int right) {
        int count=0;
        for(int i=left;i<=right;i++)
        {
            int temp=i;
            int bit=0;
            while(temp!=0)
            {
                int rem=temp%2;
                if(rem==1)
                {
                    bit++;
                }
                temp=temp/2;
            }
            int prime=0;
            for(int j=1;j<=bit;j++)
            {
                if(bit%j==0)
                {
                    prime++;
                }
            }
            if(prime==2)
            {
                count++;
            }

        }
        return count;
    }
}
// LeetCode: Binary Number with Alternating Bits
// URL: https://leetcode.com/problems/binary-number-with-alternating-bits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean hasAlternatingBits(int n) {
        StringBuilder sb=new StringBuilder();
        while(n!=0)
        {
            int rem=n%2;
            sb.append(rem);
            n=n/2;
        }
        for(int i=0;i<sb.length()-1;i++)
        {
            if(sb.charAt(i)==sb.charAt(i+1))
            {
                return false;
            }
        }
        return true;
        
    }
}
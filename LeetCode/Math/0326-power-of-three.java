// LeetCode: Power of Three
// URL: https://leetcode.com/problems/power-of-three/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPowerOfThree(int n) {
      if(n<=0)
      {
        return false;
      }
      while(n%3==0)
      {
        n=n/3;
      }
      if(n==1)
      {
        return true;
      } 
      else
      {
        return false;
      }
        
    }
}
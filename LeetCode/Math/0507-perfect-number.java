// LeetCode: Perfect Number
// URL: https://leetcode.com/problems/perfect-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean checkPerfectNumber(int num) {
     int sum=0;
     for(int i=1;i<num;i++){
        if(num%i==0){
            sum+=i;
        }
     }
     if(sum==num){
        return true;
     }   
     return false;
    }
}
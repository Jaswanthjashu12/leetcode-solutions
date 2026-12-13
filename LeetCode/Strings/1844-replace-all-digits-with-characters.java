// LeetCode: Replace All Digits with Characters
// URL: https://leetcode.com/problems/replace-all-digits-with-characters/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        for(int i=0;i<s.length();i++)
        {
            
            int ascii=arr[i];
            if(ascii>=48&&ascii<=57)
            {
                int shift=ascii-48;
                arr[i]=(char) (shift+arr[i-1]);
            }
        }
        return new String(arr);
        
    }
}
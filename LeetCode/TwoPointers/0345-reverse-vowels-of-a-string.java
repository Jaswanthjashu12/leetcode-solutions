// LeetCode: Reverse Vowels of a String
// URL: https://leetcode.com/problems/reverse-vowels-of-a-string/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (isVowel(arr[left]) && isVowel(arr[right])) {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
            else if (!isVowel(arr[left])) {
                left++;
            }
            else {
                right--;
            }
        }

        return new String(arr);
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' ||
               ch == 'O' || ch == 'U';
    }
}
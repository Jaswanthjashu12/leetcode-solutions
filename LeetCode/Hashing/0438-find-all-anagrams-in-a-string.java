// LeetCode: Find All Anagrams in a String
// URL: https://leetcode.com/problems/find-all-anagrams-in-a-string/
// Difficulty: Medium
// Synced by CodeSync AI

import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) {
            return result;
        }

        int[] freq = new int[26];

        for (int i = 0; i < m; i++) {
            freq[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i < m; i++) {
            freq[s.charAt(i) - 'a']--;
        }

        if (isZero(freq)) {
            result.add(0);
        }

        for (int i = m; i < n; i++) {

            freq[s.charAt(i - m) - 'a']++;

            freq[s.charAt(i) - 'a']--;

            if (isZero(freq)) {
                result.add(i - m + 1);
            }
        }

        return result;
    }

    private boolean isZero(int[] freq) {
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}

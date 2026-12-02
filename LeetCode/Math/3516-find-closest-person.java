// LeetCode: Find Closest Person
// URL: https://leetcode.com/problems/find-closest-person/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int findClosest(int x, int y, int z) {
        int x1, x2;

        if (z > x) {
            x1 = z - x;
        } else {
            x1 = x - z;
        }

        if (z > y) {
            x2 = z - y;
        } else {
            x2 = y - z;
        }

        if (x1 > x2) {
            return 2;
        }
        else if(x2 > x1)
        {
            return 1;
        }
        else{
            return 0;
        }

    }
}
// LeetCode: Maximum Product Subarray
// URL: https://leetcode.com/problems/maximum-product-subarray/
// Difficulty: Medium
// Synced by CodeSync AI
public class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        
        // Initialize max and min products ending at the first element
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            
            // If current is negative, swapping max and min is necessary
            if (current < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            
            // Update maxProd and minProd for current position
            maxProd = Math.max(current, maxProd * current);
            minProd = Math.min(current, minProd * current);
            
            // Update the result with the max product found so far
            result = Math.max(result, maxProd);
        }
        
        return result;
    }
}


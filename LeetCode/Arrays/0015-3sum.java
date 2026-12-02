// LeetCode: 3Sum
// URL: https://leetcode.com/problems/3sum/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {

            
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            int need = 0 - nums[i];

            while (left < right) {

                if (nums[left] + nums[right] == need) {

                    ArrayList<Integer> hi = new ArrayList<>();

                    hi.add(nums[i]);
                    hi.add(nums[left]);
                    hi.add(nums[right]);

                    list.add(hi);

                    left++;
                    right--;

                    
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    
                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }

                }
                else if (nums[left] + nums[right] > need) {
                    right--;
                }
                else {
                    left++;
                }
            }
        }

        return list;
    }
}
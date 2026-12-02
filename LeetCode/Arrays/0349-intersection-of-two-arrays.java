// LeetCode: Intersection of Two Arrays
// URL: https://leetcode.com/problems/intersection-of-two-arrays/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hm=new HashSet<>();
        ArrayList<Integer> rs=new ArrayList<>();
        for(int i=0;i<nums2.length;i++){
            hm.add(nums2[i]);
        }
        for(int j=0;j<nums1.length;j++){
            if(hm.contains(nums1[j]))
            {
                rs.add(nums1[j]);
                hm.remove(nums1[j]);
            }
        }
        int[] arr=new int[rs.size()];
        for(int i=0;i<rs.size();i++)
        {
            arr[i]=rs.get(i);
        }
        return arr;
    }
}
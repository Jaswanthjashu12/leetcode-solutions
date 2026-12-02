// LeetCode: Sort an Array
// URL: https://leetcode.com/problems/sort-an-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;
        
    }
    public void mergesort(int[] arr,int left,int right)
    {
        if(left<right)
        {
            int mid=left+(right-left)/2;
            mergesort(arr,left,mid);
            mergesort(arr,mid+1,right);
            merge(arr,left,mid,right);
        }
    }
    public void merge(int[] arr,int left,int mid,int right)
    {
        int i=left;
        int j=mid+1;
        int k=0;
        int[] temp=new int[right-left+1];
        while(i<=mid&&j<=right)
        {
            if(arr[i]<=arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid)
        {
            temp[k]=arr[i];
            i++;
            k++;
        }
        while(j<=right)
        {
            temp[k]=arr[j];
            j++;
            k++;
        }
        for(int x=0;x<temp.length;x++)
    {
        arr[left+x]=temp[x];
    }
    }
}
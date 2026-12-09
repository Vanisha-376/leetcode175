// Last updated: 12/9/2026, 9:37:54 AM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n=nums.length;
4        int l=0;
5     for(int i=0;i<n;i++){
6        if(nums[i]!=val){
7           nums[l]=nums[i];
8           l++;
9        }
10     }
11     
12     return l;
13   
14
15    }
16}
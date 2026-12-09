// Last updated: 12/9/2026, 7:59:27 AM
1class Solution {
2   public void merge(int[] nums1, int m, int[] nums2, int n) {
3      int l=0;
4      for(int i=m;i<nums1.length;i++){
5        
6         nums1[i]+=nums2[l];
7          l++;
8       
9      }
10 Arrays.sort(nums1);
11      
12    }
13}
// Last updated: 12/18/2026, 9:35:37 AM
1
2class Solution {
3    public int findPeakElement(int[] nums) {
4     int index=0;
5     int max=nums[0];
6     for(int i=1;i<nums.length;i++){
7        if(nums[i]>max){
8            max=nums[i];
9            index=i;
10        }
11     }
12     return index;
13    }
14}
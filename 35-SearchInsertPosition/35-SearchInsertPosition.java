// Last updated: 12/9/2026, 11:40:52 AM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3       int n=nums.length;
4       int j =0;
5    if(target>nums[n-1]){
6        return n;
7       }
8       for(int i=0;i<n-1 ;i++){
9        j =i+1;
10        if(target==nums[i]){
11            return i;
12        }
13        else if(target>nums[i] && target<=nums[j]){
14            return j;
15
16        }
17       }
18     return 0 ;
19    }
20}
// Last updated: 12/18/2026, 10:35:05 AM
1class Solution {
2    public int findMin(int[] nums) {
3        int n=nums.length-1;
4        int last=nums[n];
5        int left=0;
6        int right=n;
7       
8       
9       while(left<right){
10            int mid=left+(right-left)/2;
11             if(nums[mid]>last){
12                left=mid+1;  
13             }
14            else right=mid;
15           
16        }
17        return  nums[left] ;
18    }
19}
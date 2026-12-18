// Last updated: 12/18/2026, 10:18:28 AM
1class Solution {
2    public int findMin(int[] nums) {
3        int left=0;
4        int right=nums.length-1;
5       
6        Arrays.sort(nums);
7         int min=nums[0];
8        for(int i=1;i<nums.length;i++){
9            int mid=left+(right-left)/2;
10             if(nums[mid]<min){
11                left=mid+1;  
12             }
13             else if(nums[mid] > min){
14                right=mid-1;
15            }
16            else{
17                min=nums[mid];
18            }
19        }
20        return min;
21    }
22}
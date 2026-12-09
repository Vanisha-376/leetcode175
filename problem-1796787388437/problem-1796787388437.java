// Last updated: 12/9/2026, 9:06:28 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3     int n=nums.length;
4    int a=(n*(n+1))/2;
5    int sum=0;
6    for(int i=0;i<n;i++){
7        sum+=nums[i];
8    }
9    int rem =a-sum;
10    return rem;
11    }
12}
13
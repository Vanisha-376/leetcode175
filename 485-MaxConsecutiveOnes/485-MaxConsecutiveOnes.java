// Last updated: 12/8/2026, 2:22:27 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1){
7                count++;
8                if(count>max){
9                    max=count;
10                }
11            }else{
12                count=0;
13            }
14        }
15        return max;
16    }
17}
// Last updated: 12/22/2026, 11:07:42 AM
1class Solution {
2    public int subarraysDivByK(int[] nums, int k) {
3        HashMap<Integer,Integer>map=new HashMap<>();
4        map.put(0,1);
5        int sum=0;
6        int count=0;
7        for(int i=0;i<nums.length;i++){
8            sum+=nums[i];
9            int rem=sum%k;
10            if(rem<0){
11                rem+=k;
12
13            }  
14            if(map.containsKey(rem)){
15                count+=map.get(rem);
16            }    
17            map.put(rem,map.getOrDefault(rem,0)+1);
18
19             }
20             return count;
21    }
22}
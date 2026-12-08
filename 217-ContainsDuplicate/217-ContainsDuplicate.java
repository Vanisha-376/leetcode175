// Last updated: 12/8/2026, 3:22:13 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashMap<Integer,Integer>map=new HashMap<>();
4        for(int num :nums){
5            if(map.containsKey(num)){
6                return true;
7            }else{
8                map.put(num,1);
9           }
10        }
11        return false;
12    }
13}
14
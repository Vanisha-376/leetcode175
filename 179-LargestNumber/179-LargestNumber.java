// Last updated: 12/24/2026, 9:17:47 AM
1class Solution {
2    public String largestNumber(int[] nums) {
3        String[] arr = new String[nums.length];
4        for(int i = 0; i < nums.length; i++){
5            arr[i] = String.valueOf(nums[i]);
6        }
7        Arrays.sort(arr,(a, b) -> (b+a).compareTo(a+b));
8        if(arr[0].equals("0")){
9            return "0";
10        }
11        StringBuilder sb = new StringBuilder();
12        for(String str : arr){
13            sb.append(str);
14        }
15        return sb.toString();
16    }
17}
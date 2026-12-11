// Last updated: 12/11/2026, 10:16:06 AM
1class Solution {
2    public int firstUniqChar(String s) {
3       Map<Character,Integer> map =new HashMap<>();
4       char ch[]=s.toCharArray();
5       for(char c:ch){
6        map.put(c,map.getOrDefault(c,0)+1);
7       }
8       for(int i=0;i<s.length();i++){
9        if(map.get(s.charAt(i))==1){
10            return i;
11        }
12       }
13       return -1;
14       
15    }
16}
// Last updated: 12/11/2026, 2:46:53 PM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3       String ans="";
4       Arrays.sort(strs);
5       String first=strs[0];
6       String last=strs[strs.length-1];
7       for(int i=0;i<first.length();i++){
8        if(first.charAt(i)==last.charAt(i)){
9            ans=ans+first.charAt(i);
10        }else{
11            break;
12        }
13       }
14       return ans;
15    }
16}
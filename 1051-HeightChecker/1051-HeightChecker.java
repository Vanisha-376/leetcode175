// Last updated: 12/24/2026, 9:17:09 AM
1class Solution {
2    public int heightChecker(int[] heights) {
3        int h=heights.length;
4        int exp[]=new int[h];
5        for(int i=0;i<h;i++){
6          exp[i]=heights[i];
7        }
8        int count=0;
9        Arrays.sort(heights);
10        for(int i=0;i<h;i++){
11            if(heights[i]!=exp[i]){
12                count+=1;
13            }
14        }
15        return count;
16    }
17}
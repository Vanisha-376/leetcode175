// Last updated: 12/21/2026, 9:49:40 AM
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        int arr[][]=new int[m][n];
4       
5      
6      if(original.length!=m*n){
7        return new int[0][0];
8      }
9      for(int i=0;i<m*n;i++){
10        arr[i/n][i%n]=original[i];
11      }
12      return arr;
13    }
14}
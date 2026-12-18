// Last updated: 12/18/2026, 11:41:26 AM
1class Solution {
2    public boolean isPerfectSquare(int num) {
3        if(num==0){
4            return false;
5        }
6     for(long i=1;i*i<=num;i++){
7        if(num==i*i){
8           return true;
9        }
10     }
11     return false;
12    }
13}
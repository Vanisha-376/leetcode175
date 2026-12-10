// Last updated: 12/10/2026, 1:43:38 PM
1class Solution {
2    public boolean isPalindrome(String s) {
3      
4        int start = 0;
5        int last = s.length() - 1;
6        while(start <= last) {
7        	char currFirst = s.charAt(start);
8        	char currLast = s.charAt(last);
9        	if (!Character.isLetterOrDigit(currFirst )) {
10        		start++;
11        	} else if(!Character.isLetterOrDigit(currLast)) {
12        		last--;
13        	} else {
14        		if (Character.toLowerCase(currFirst) != Character.toLowerCase(currLast)) {
15        			return false;
16        		}
17        		start++;
18        		last--;
19        	}
20        }
21        return true;
22    }
23}
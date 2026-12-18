// Last updated: 12/18/2026, 12:17:48 PM
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        if (s.length() == 0) {
4            return true;
5        }
6
7        int i = 0;
8        for (int j = 0; j < t.length(); j++) {
9            if (s.charAt(i) == t.charAt(j)) {
10                i++;
11                if (i == s.length()) {
12                    return true;
13                }
14            }
15        }
16
17        return false;
18    }
19}
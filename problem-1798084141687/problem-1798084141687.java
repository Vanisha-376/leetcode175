// Last updated: 12/24/2026, 9:19:01 AM
1class Solution {
2    public int hIndex(int[] citations) {
3        int papers = citations.length;
4        int[] citationBuckets = new int[papers + 1];
5
6        for (int citation : citations) {
7            citationBuckets[Math.min(citation, papers)]++;
8        }
9
10        int cumulativePapers = 0;
11        for (int hIndex = papers; hIndex >= 0; hIndex--) {
12            cumulativePapers += citationBuckets[hIndex];
13            if (cumulativePapers >= hIndex) {
14                return hIndex;
15            }
16        }
17        return 0;        
18    }
19}
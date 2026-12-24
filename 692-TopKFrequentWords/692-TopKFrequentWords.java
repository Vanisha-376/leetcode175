// Last updated: 12/24/2026, 9:20:34 AM
1class Solution {
2    public List<String> topKFrequent(String[] words, int k) {
3        Map<String, Integer> map = new HashMap<>();
4
5        // Step 1: Count frequencies
6        for (String word : words) {
7            map.put(word, map.getOrDefault(word, 0) + 1);
8        }
9
10        // Step 2: Transfer to list and sort
11        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
12
13        list.sort((a, b) -> {
14            if (!a.getValue().equals(b.getValue())) {
15                return b.getValue() - a.getValue(); // frequency descending
16            }
17            return a.getKey().compareTo(b.getKey()); // lexicographically ascending
18        });
19
20        // Step 3: Collect top k
21        List<String> res = new ArrayList<>();
22        for (int i = 0; i < k; i++) {
23            res.add(list.get(i).getKey());
24        }
25
26        return res;
27    }
28}
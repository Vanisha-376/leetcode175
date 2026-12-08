// Last updated: 12/8/2026, 3:59:18 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        HashSet<Integer> numSet = new HashSet<>();
4        for (int num : nums) {
5            numSet.add(num);
6        }
7        
8        ArrayList<Integer> result = new ArrayList<>();
9        for (int i = 1; i <= nums.length; i++) {
10            if (!numSet.contains(i)) {
11                result.add(i);
12            }
13        }
14        
15        return result;        
16    }
17}
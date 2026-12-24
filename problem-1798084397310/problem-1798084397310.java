// Last updated: 12/24/2026, 9:23:17 AM
1public class Solution {
2
3    public ListNode mergeNodes(ListNode head) {
4        // Initialize a sentinel/dummy node with the first non-zero value.
5        ListNode modify = head.next;
6        ListNode nextSum = modify;
7
8        while (nextSum != null) {
9            int sum = 0;
10            // Find the sum of all nodes until you encounter a 0.
11            while (nextSum.val != 0) {
12                sum += nextSum.val;
13                nextSum = nextSum.next;
14            }
15
16            // Assign the sum to the current node's value.
17            modify.val = sum;
18            // Move nextSum to the first non-zero value of the next block.
19            nextSum = nextSum.next;
20            // Move modify also to this node.
21            modify.next = nextSum;
22            modify = modify.next;
23        }
24        return head.next;
25    }
26}
// Last updated: 12/23/2026, 11:34:14 AM
1class Solution {
2    public ListNode removeNodes(ListNode head) {
3        ListNode cur = head;
4        Stack<ListNode> stack = new Stack<>();
5        
6        while (cur != null) {
7            while (!stack.isEmpty() && stack.peek().val < cur.val) {
8                stack.pop();
9            }
10            stack.push(cur);
11            cur = cur.next;
12        }
13        
14        ListNode nxt = null;
15        while (!stack.isEmpty()) {
16            cur = stack.pop();
17            cur.next = nxt;
18            nxt = cur;
19        }
20        
21        return cur;
22    }
23}
import java.util.*;

class Solution {
public ListNode rotateRight(ListNode head, int k) {
if (head == null || head.next == null) {
return head;
}

    ArrayList<ListNode> list = new ArrayList<>();
    ListNode curr = head;
    while (curr != null) {
        list.add(curr);
        curr = curr.next;
    }
    int n = list.size();
    k = k % n;
    if (k == 0) {
        return head;
    }
    int newHeadIndex = n - k;
    ListNode newHead = list.get(newHeadIndex);
    ListNode newTail = list.get(newHeadIndex - 1);
    newTail.next = null;
    list.get(n - 1).next = head;
    return newHead;
}

}
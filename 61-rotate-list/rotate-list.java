class Solution {
public ListNode rotateRight(ListNode head, int k) {
if (head == null || head.next == null || k == 0) {
return head;
}

    // Calculate length and find the last node
    int n = 1;
    ListNode tail = head;
    while (tail.next != null) {
        tail = tail.next;
        n++;
    }
    // Handle rotations greater than list length
    k = k % n;
    if (k == 0) {
        return head;
    }
    // Make the linked list circular
    tail.next = head;
    // Find the new tail
    int stepsToNewTail = n - k - 1;
    ListNode newTail = head;
    for (int i = 0; i < stepsToNewTail; i++) {
        newTail = newTail.next;
    }
    // Set the new head and break the circle
    ListNode newHead = newTail.next;
    newTail.next = null;
    return newHead;
}

}
class Solution {

    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        int length = 0;
        ListNode curr = head;

        while (curr != null) {
            length++;
            curr = curr.next;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        for (int size = 1; size < length; size *= 2) {

            ListNode prev = dummy;
            curr = dummy.next;

            while (curr != null) {

                ListNode left = curr;
                ListNode right = split(left, size);
                curr = split(right, size);

                prev = merge(left, right, prev);
            }
        }

        return dummy.next;
    }

    private ListNode split(ListNode head, int size) {
        if (head == null) {
            return null;
        }

        for (int i = 1; head.next != null && i < size; i++) {
            head = head.next;
        }

        ListNode second = head.next;
        head.next = null;

        return second;
    }

    private ListNode merge(ListNode left, ListNode right,
                           ListNode prev) {

        ListNode curr = prev;

        while (left != null && right != null) {

            if (left.val <= right.val) {
                curr.next = left;
                left = left.next;
            } else {
                curr.next = right;
                right = right.next;
            }

            curr = curr.next;
        }

        if (left != null) {
            curr.next = left;
        } else {
            curr.next = right;
        }

        while (curr.next != null) {
            curr = curr.next;
        }

        return curr;
    }
}
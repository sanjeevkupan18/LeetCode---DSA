class Solution {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        l1 = reverse(copyList(l1));
        l2 = reverse(copyList(l2));

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;

            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        return reverse(dummy.next);
    }

    private ListNode reverse(ListNode head) {

        ListNode prev = null;

        while (head != null) {

            ListNode next = head.next;

            head.next = prev;
            prev = head;
            head = next;
        }

        return prev;
    }

    private ListNode copyList(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (head != null) {

            curr.next = new ListNode(head.val);
            curr = curr.next;

            head = head.next;
        }

        return dummy.next;
    }
}
class Solution {

    class Result {
        ListNode head;
        int carry;

        Result(ListNode head, int carry) {
            this.head = head;
            this.carry = carry;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        int len1 = length(l1);
        int len2 = length(l2);

        if (len1 < len2) {

            ListNode temp = l1;
            l1 = l2;
            l2 = temp;

            int t = len1;
            len1 = len2;
            len2 = t;
        }

        Result result = addHelper(l1, l2, len1 - len2);

        if (result.carry > 0) {

            ListNode node = new ListNode(result.carry);

            node.next = result.head;

            return node;
        }

        return result.head;
    }

    private Result addHelper(ListNode l1, ListNode l2, int diff) {

        if (l1 == null) {
            return new Result(null, 0);
        }

        Result next;

        int sum;

        if (diff > 0) {

            next = addHelper(l1.next, l2, diff - 1);

            sum = l1.val + next.carry;

        } else {

            next = addHelper(l1.next, l2.next, 0);

            sum = l1.val + l2.val + next.carry;
        }

        int carry = sum / 10;

        ListNode node = new ListNode(sum % 10);

        node.next = next.head;

        return new Result(node, carry);
    }

    private int length(ListNode head) {

        int len = 0;

        while (head != null) {
            len++;
            head = head.next;
        }

        return len;
    }
}
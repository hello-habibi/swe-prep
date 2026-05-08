class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class Solution {
    public ListNode reverse(ListNode head) {
        ListNode c = head;
        ListNode p = null;
        ListNode n = null;

        while (c != null) {
            n = c.next;
            c.next = p;
            p = c;
            c = n;
        }

        return p;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1 = reverse(l1);
        l2 = reverse(l2);

        ListNode head = l1;
        ListNode dummy = head;

        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            if (l1 != null) {
                carry += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                carry += l2.val;
                l2 = l2.next;
            }

            dummy.next = new ListNode(carry % 10);
            carry /= 10;

            dummy = dummy.next;
        }

        head = reverse(head.next);

        return head;
    }
}
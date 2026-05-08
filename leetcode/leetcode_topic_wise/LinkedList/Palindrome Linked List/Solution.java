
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

class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head.next == null)
            return true;

        int len = 0;
        ListNode dummy = head;

        while (dummy != null) {
            len++;
            dummy = dummy.next;
        }

        boolean isOdd = len % 2 == 1 ? true : false;

        len /= 2;

        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;

        while (len > 0) {
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
            len--;
        }

        if (isOdd == true) {
            dummy = curr.next;
        } else {
            dummy = curr;
        }

        while (dummy != null) {
            if (prev.val != dummy.val) {
                return false;
            }

            prev = prev.next;
            dummy = dummy.next;
        }

        return true;
    }
}
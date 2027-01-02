class Solution {
    public int length(ListNode temp) {
        if (temp == null) return 0;
        return 1 + length(temp.next);
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int len1 = length(l1);
        int len2 = length(l2);
        if (len1 < len2) {
            ListNode temp = l1;
            l1 = l2;
            l2 = temp;
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        int carry = 0;

        while (l1 != null) {
            int sum = carry + l1.val + (l2 == null ? 0 : l2.val);
            carry = sum / 10;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;

            l1 = l1.next;
            if (l2 != null) {
                l2 = l2.next;
            }
        }

        if (carry > 0) {
            temp.next = new ListNode(carry);
        }

        return dummy.next;
    }
}
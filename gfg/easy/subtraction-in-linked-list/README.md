# Subtraction in Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two linked lists representing two large positive numbers, subtract the smaller number from the larger one and return the head of the linked list representing the result.

The returned linked list must not contain any leading zeros, except when the resulting number is zero itself (which should be represented as a single node with value 0).

 **Examples:** 

```
Input: head1: 1->0->0, head2: 1->2
Output: 8->8
Explanation: First linked list represents 100 and the second one represents 12. 12 subtracted from 100 gives us 88 as the result. It is represented as 8->8 in the linked list.

``` ```
Input: head1: 6->3, head2: 7->1->0
Output: 6->4->7
Explanation: First linked list represents 63 and the second one represents 710. 63 subtracted from 710 gives us 647 as the result. It is represented as 6->4->7 in the linked list.
```

## Solution

**Language:** Java  
**Runtime:** 1.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T08:10:04.614Z  

```java
class Solution {
    private Node reverse(Node head) {
        Node prev = null;
        while (head != null) {
            Node next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    private Node trimZeros(Node head) {
        while (head != null && head.data == 0 && head.next != null) {
            head = head.next;
        }
        return head;
    }

    private int size(Node head) {
        int n = 0;
        while (head != null) {
            n++;
            head = head.next;
        }
        return n;
    }

    private boolean isFirstSmaller(Node a, Node b) {
        int n1 = size(a), n2 = size(b);
        if (n1 != n2) return n1 < n2;
        while (a != null && b != null) {
            if (a.data != b.data) return a.data < b.data;
            a = a.next;
            b = b.next;
        }
        return false;
    }

    public Node subLinkedList(Node head1, Node head2) {
        Node h1 = trimZeros(head1);
        Node h2 = trimZeros(head2);

        if (isFirstSmaller(h1, h2)) {
            Node tmp = h1;
            h1 = h2;
            h2 = tmp;
        }

        h1 = reverse(h1);
        h2 = reverse(h2);

        Node dummy = new Node(0);
        Node curr = dummy;
        int borrow = 0;

        while (h1 != null) {
            int d1 = h1.data - borrow;
            int d2 = (h2 != null) ? h2.data : 0;

            if (d1 < d2) {
                d1 += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            curr.next = new Node(d1 - d2);
            curr = curr.next;

            h1 = h1.next;
            if (h2 != null) h2 = h2.next;
        }

        return trimZeros(reverse(dummy.next));
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/subtraction-in-linked-list/1)
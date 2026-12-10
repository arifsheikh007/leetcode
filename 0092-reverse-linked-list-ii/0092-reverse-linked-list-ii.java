/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode curr = head;
        ListNode prev = null;

        for (int i = 0; i < left - 1; i++) {
            prev = curr;
            curr = curr.next;
        }

        int count = right - left + 1;

        ListNode tail = curr;
        ListNode reversePrev = null;

        for (int i = 0; i < count; i++) {
            ListNode next = curr.next;
            curr.next = reversePrev;
            reversePrev = curr;
            curr = next;
        }

        if (prev != null) {
            prev.next = reversePrev;
        } else {
            head = reversePrev;
        }

        tail.next = curr;

        return head;
    }
}
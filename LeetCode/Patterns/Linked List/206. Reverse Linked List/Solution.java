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
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;       // New tail starts as null
        ListNode curr = head;       // Start at the original head

        while (curr != null) {      // Loop through every node
            ListNode nextTemp = curr.next; // 1. Save the next node before breaking the link
            curr.next = prev;              // 2. Reverse the arrow to point backward
            prev = curr;                   // 3. Move prev one step forward
            curr = nextTemp;               // 4. Move curr one step forward
        }

        return prev; // prev is now at the new head
    }
}
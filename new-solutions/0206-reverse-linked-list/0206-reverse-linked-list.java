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

        if(head == null || head.next == null) return head;
        ListNode last = null;

        while(last != head) {
            ListNode temp1 = head;
            while(temp1.next != last) {

                int t = temp1.val;
                temp1.val = temp1.next.val;
                temp1.next.val = t;

                temp1 = temp1.next;
            }

            last = temp1;
        }

        return head;
    }
}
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
        if ( head == null || head.next == null ){
            return head;
        }else{
            ListNode newHead = reverseList(head.next);
            ListNode temp = head.next.next;
            head.next.next = head;
            head.next = temp;
            return newHead;
        }
    }
}

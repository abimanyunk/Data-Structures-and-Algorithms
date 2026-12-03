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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode node = new ListNode(0,null);
        node.next = head;
        ListNode start = node;
        ListNode end = node;
        for(int i = 0 ; i < n ; i += 1){
            end = end.next;
            if(end.next == null){
                return head.next;
            }
        }        
        while(end.next != null){
            start = start.next;
            end = end.next;
        }
        start.next = start.next.next;
        return node.next;
    }
}
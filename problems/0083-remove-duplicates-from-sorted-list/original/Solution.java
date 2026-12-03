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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode start = head;
        if(start == null || start.next == null){
            return head;
        }
        ListNode end = start.next;
        while(start != null && end != null){
            if(start.val == end.val){
                end = end.next;
            }
            else{
                start.next = end;
                end = end.next;
                start = start.next;
            }
        }
        start.next = null;
        return head;
    }
}
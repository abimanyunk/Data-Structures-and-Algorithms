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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode Head = new ListNode(0,null);
        ListNode Temp = Head;
        while(list1 != null && list2 != null){
            int value = 0;
            if(list1.val < list2.val){
                value = list1.val;
                list1 = list1.next;
            }
            else{
                value = list2.val;
                list2 = list2.next;
            }
            ListNode new_node = new ListNode(value,null);
            Temp.next = new_node;
            Temp = Temp.next;
        }
        while(list1 != null){
            ListNode new_node = new ListNode(list1.val,null);
            Temp.next = new_node;
            Temp = Temp.next;
            list1 = list1.next;
        }
        while(list2 != null){
            ListNode new_node = new ListNode(list2.val,null);
            Temp.next = new_node;
            Temp = Temp.next;
            list2 = list2.next;
        }
        return Head.next;
    }
}
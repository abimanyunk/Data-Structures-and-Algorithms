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
    public ListNode merge(ListNode list1, ListNode list2){
        ListNode Head = new ListNode(0,null);
        ListNode Temp = Head;
        ListNode node;

        while(list1 != null && list2 != null)
        {
            if(list1.val <= list2.val){
                node = new ListNode(list1.val,null);
                Temp.next = node;
                list1 = list1.next;
            }
            else
            {
                node = new ListNode(list2.val,null);
                Temp.next = node;
                list2 = list2.next;
            }
            Temp = Temp.next;
        }
        while(list1 != null){
            node = new ListNode(list1.val,null);
            Temp.next = node;
            list1 = list1.next;
            Temp = Temp.next;
        }
        while(list2 != null){
            node = new ListNode(list2.val,null);
            Temp.next = node;
            list2 = list2.next;
            Temp = Temp.next;
        }
        Temp.next = null;
        return Head.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        // Perform pairwise merging
        int interval = 1;
        while (interval < lists.length) {
            for (int i = 0; i + interval < lists.length; i = i + interval * 2) {
                lists[i] = merge(lists[i], lists[i + interval]);
            }
            interval *= 2;
        }

        return lists[0];
    }

}
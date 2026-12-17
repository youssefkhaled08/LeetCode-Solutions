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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode sortedList = null;

        for(int i = 0; i < lists.length; i++){
            sortedList = mergeLists(sortedList, lists[i]);
        }

        return sortedList;
        
    }
    private ListNode mergeLists(ListNode list1, ListNode list2){
        ListNode sortedList = new ListNode(0);
        ListNode current = sortedList;

        while(list1 != null && list2 != null){
            if(list1.val < list2.val){
                current.next = list1;
                list1 = list1.next;
            }else{
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        if(list1 == null){
            current.next = list2;
        }
        if(list2 == null){
            current.next = list1;
        }
        return sortedList.next;
    }
}
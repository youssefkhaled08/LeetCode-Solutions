/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Set<ListNode> listA = new HashSet<>();
        ListNode ptrA = headA;
        while(ptrA != null){
            listA.add(ptrA);
            ptrA = ptrA.next;
        }

        ListNode ptrB = headB;
        while(ptrB != null){
            if(listA.contains(ptrB))
                return ptrB;
            ptrB = ptrB.next;
        }

        return null;
    }
}
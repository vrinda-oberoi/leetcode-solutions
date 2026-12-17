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
        if(head == null || head.next == null){
            return head;
        }
        ListNode temp = head;
        ListNode move = temp.next;

        while(move != null){
            if(temp.val == move.val){
                temp.next = move.next;
                move = move.next;
            }else{
                temp = move;
                move = move.next;
            }
        }

        return head;
    }
}
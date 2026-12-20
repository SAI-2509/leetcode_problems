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
    public ListNode swapPairs(ListNode head) {
        if(head==null){
            return null;
        }
        if(head.next==null){
            return head;
        }
        ListNode dummy=head.next;
        ListNode temp1=head;
        ListNode curr =temp1;
        ListNode temp2=head.next;
        while(temp1.next!=null && temp2!=null){
            // ListNode curr =temp1;
            curr.next=temp2;
            curr=temp1;
            temp1.next=temp2.next;
            //curr.next=temp2;
           // curr=temp2;
            temp2.next=temp1;
            if(temp1.next==null && temp2.next.next==null){
                break;
            }else{
                temp1=temp1.next;
                temp2=temp1.next;
            }
        }
        return dummy;
    }
}
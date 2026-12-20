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
        int count=0;
        ListNode temp=head;
        if(head==null){
            return null;
        }
       
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        int gap=count-n;
        if(gap==0){
            return head.next;
        }
        ListNode temp1=head;
        for(int i=1;i<gap;i++){
            temp1=temp1.next;
        }
        temp1.next=temp1.next.next;
      //  temp1=temp1.next;
        return head;

        
        
    }
}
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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode odd=head;
        ListNode even=head.next;
        ListNode head1=null;
        ListNode tail1=null;
        while(odd!=null ){
            ListNode temp1=new ListNode(odd.val);
            if(odd.next!=null){
            odd=odd.next.next;
            }else{
                odd=null;
            }
            if(head1==null){
                head1=temp1;
                tail1=temp1;
            }else{
                tail1.next=temp1;
                tail1=temp1;
            }

        }
        ListNode head2=null;
        ListNode tail2=null;
        while(even!=null){
            ListNode temp2=new ListNode(even.val);
            if(even.next!=null){
            even=even.next.next;
            }else{
                even=null;
            }
            if(head2==null){
                head2=temp2;
                tail2=temp2;
            }else{
                tail2.next=temp2;
                tail2=temp2;
            }

        }
        tail1.next=head2;
        return head1;
        
    }
}
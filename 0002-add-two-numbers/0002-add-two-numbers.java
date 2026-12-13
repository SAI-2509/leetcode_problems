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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode t1=l1;
        ListNode t2=l2;
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        
        int carry=0;
        while(t1!=null && t2!=null){
            int sum=carry;
            if(t1!=null){
                sum+=t1.val;
            }
            if(t2!=null){
                sum+=t2.val;
            }
            carry=sum/10;
            ListNode temp=new ListNode(sum%10);
            curr.next=temp;
            curr=curr.next;
            t1=t1.next;
            t2=t2.next;

        }
        while(t1!=null){
            int sum=0;
            sum+=carry+t1.val;
            carry=sum/10;
            ListNode temp=new ListNode(sum%10);
            curr.next=temp;
            curr=curr.next;
            t1=t1.next;
        }
         while(t2!=null){
            int sum=0;
            sum+=carry+t2.val;
            carry=sum/10;
            
            ListNode temp=new ListNode(sum%10);
            curr.next=temp;
            curr=curr.next;
            t2=t2.next;
        }
        if(carry>0){
            ListNode temp=new ListNode(carry);
            curr.next=temp;
            curr=curr.next;

        }
        return dummy.next;
    }
}
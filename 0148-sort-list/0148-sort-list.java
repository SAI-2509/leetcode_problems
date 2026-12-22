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
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second=slow.next;
        slow.next=null;
        ListNode left=sortList(head);
        ListNode right=sortList(second);
        return merge(left,right);
        

        
    }
    ListNode merge(ListNode left,ListNode right){
        if(left==null){
            return right;
        }
        if(right==null){
            return left;
        }
        ListNode head=null;
        ListNode tail=null;
        ListNode temp=null;
        while(left!=null && right!=null){
            if(left.val<=right.val){
                temp=new ListNode(left.val);
                left=left.next;
            }else{
                temp=new ListNode(right.val);
                right=right.next;
            }
            if(head==null){
                head=temp;
                tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
        } 
        if(left!=null){
            tail.next=left;
        }
        if(right!=null){
            tail.next=right;
        }
        return head;
    }
}
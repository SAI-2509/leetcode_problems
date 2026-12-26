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
        ArrayList<Integer>res=new ArrayList<>();
        if(head==null){
            return null;
        }
        if(head.next==null){
            return head;
        }
        ListNode t1=head;
        ListNode t2=head.next;
        int duplicate=Integer.MIN_VALUE;
        while(t1!=null && t2!=null){
            if(t1.val==t2.val){
                duplicate=t1.val;
            }
            else if(t1.val!=t2.val && t1.val!=duplicate){
                res.add(t1.val);
            }
            t1=t1.next;
            t2=t2.next;
        }
        while(t1!=null ){
            if(t1!=null && t1.val!=duplicate){
            res.add(t1.val);
            }
            t1=t1.next;
        }
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        for(int x:res){
            ListNode temp1=new ListNode(x);
            temp.next=temp1;
            temp=temp1;
        }
        return dummy.next;
    }
}
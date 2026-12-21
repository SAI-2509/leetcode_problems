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
    public ListNode deleteMiddle(ListNode head) {
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        int mid=count/2;
        if(mid==0){
            return null;
        }
        temp=head;
        for(int i=1;i<mid;i++){
            temp=temp.next;

        }
        temp.next=temp.next.next;
        return head;
        
    }
}
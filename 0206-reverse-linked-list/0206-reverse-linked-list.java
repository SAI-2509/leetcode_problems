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
    public ListNode reverseList(ListNode head) {
        ArrayList<Integer> arr =new ArrayList<>();
        ListNode temp=head;
        if(head==null){
            return head;
        }
        while(temp!=null){
            arr.add(temp.val);
            temp=temp.next;
        }
        int n=arr.size();
        ListNode temp1=head;
        for(int i=n-1;i>=0;i--){
            temp1.val=arr.get(i);
            temp1=temp1.next;
        }
        return head;
        
    }
}
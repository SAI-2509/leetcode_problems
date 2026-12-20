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
    public ListNode rotateRight(ListNode head, int k) {
        int count=0;
        ListNode temp=head;
        if(head==null){
            return null;
        }
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        k=k%count;
        if(k==0){
            return head;
        }
        int[] arr=new int[count];
        temp=head;
        for(int i=0;i<count;i++){
            arr[i]=temp.val;
            temp=temp.next;
        }
        reverse(arr,0,count-1);
        reverse(arr,0,k-1);
        reverse(arr,k,count-1);
        ListNode dummy=new ListNode(-1);
        temp=dummy;
        for(int i=0;i<count;i++){
            ListNode n=new ListNode(arr[i]);
            temp.next=n;
            temp=n;
        }
        return dummy.next;
        
    }
    void reverse(int[] arr,int i,int j){
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }

}
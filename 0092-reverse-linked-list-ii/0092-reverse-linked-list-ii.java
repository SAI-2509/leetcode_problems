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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null){
            return null;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        int[] arr=new int[count];
        temp=head;
        for(int i=0;i<count;i++){
            arr[i]=temp.val;
            temp=temp.next;
        }
        reverse(arr,left,right);
        ListNode dummy=new ListNode(-1);
       // ListNode temp1=new ListNode(arr[0]);
        temp=dummy;
        //-1 1
        for(int i=0;i<count;i++){
            ListNode temp1=new ListNode(arr[i]);
            temp.next=temp1;
            temp=temp1;

        }
        return dummy.next;
    }
    void reverse(int[] arr,int left,int right){
        int i=left-1;
        int j=right-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
       
    }
}
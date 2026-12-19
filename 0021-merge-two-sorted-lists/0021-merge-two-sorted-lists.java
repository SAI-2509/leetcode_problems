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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode i=list1;
        ListNode j=list2;
        ArrayList<Integer>arr=new ArrayList<>();
        
        while(i!=null){
            arr.add(i.val);
            i=i.next;
        }
        while(j!=null){
            arr.add(j.val);
            j=j.next;
        }
        Collections.sort(arr);
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        int n=arr.size();
        for(int k=0;k<=n-1;k++){
            ListNode temp1=new ListNode(arr.get(k));
            temp.next=temp1;
            temp=temp1;
        }
     return dummy.next;   
    }
}
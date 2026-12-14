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
        Stack<Integer>st1=new Stack<>();
        Stack<Integer>st2=new Stack<>();
        ListNode temp1=l1;
        ListNode temp2=l2;
        int carry=0;
        int index_1=-1;
        int index_2=-1;
        ListNode dummy=new ListNode(-1);
        ListNode head=dummy;
        while(temp1!=null){
            index_1++;
            st1.push(temp1.val);
            temp1=temp1.next;

        }
        while(temp2!=null){
            index_2++;
            st2.push(temp2.val);
            temp2=temp2.next;
        }
        while(index_1!=-1 && index_2!=-1){
            int sum=0;
            sum+=carry+st1.pop()+st2.pop();
            ListNode temp=new ListNode(sum%10);
            carry=sum/10;
            head.next=temp;
            head=head.next;
            index_1--;
            index_2--;
            
        }
        while(index_1!=-1){
            int sum=0;
            sum+=carry+st1.pop();
            ListNode temp=new ListNode(sum%10);
            carry=sum/10;
            head.next=temp;
            head=head.next;
            index_1--;

        }
        while(index_2!=-1){
            int sum=0;
            sum+=carry+st2.pop();
            ListNode temp=new ListNode(sum%10);
            carry=sum/10;
            head.next=temp;
            head=head.next;
            index_2--;

        }
        if(carry>0){
            ListNode temp=new ListNode(carry);
            head.next=temp;
            head=head.next;
        }
        Stack<Integer>st=new Stack<>();
        ListNode result_node=dummy;
        int index=-1;
        while(result_node!=null){
            index++;
            st.push(result_node.val);
            result_node=result_node.next;
        }
        ListNode dummy1=new ListNode(-1);
        ListNode result_head=dummy1;
        index--;
        while(index!=-1){
            ListNode temp=new ListNode(st.pop());
            index--;
            result_head.next=temp;
            result_head=result_head.next;
        }
    
        return dummy1.next;
    }
}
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
    public boolean isPalindrome(ListNode head) {
        boolean palindrome=true;
        ListNode temp=head;
        ArrayList<Integer>arr=new ArrayList<>();
        if(head==null){
            return false;
        }
        while(temp!=null){
            arr.add(temp.val);
            temp=temp.next;
        }
        int n=arr.size();
        int i=0;
        int j=n-1;
        while(i<j){
            if(arr.get(i)!=arr.get(j)){
                palindrome=false;
            }
            i++;
            j--;
        }
        return palindrome;
    }
}
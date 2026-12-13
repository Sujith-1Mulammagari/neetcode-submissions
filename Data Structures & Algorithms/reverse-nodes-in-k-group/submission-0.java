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
    public ListNode reverseKGroup(ListNode head1, int k) {
        if(head1==null){
            return null;
        }
        ListNode dummy=new ListNode(0);
        dummy.next=head1;
        ListNode head=dummy;
        ListNode first=dummy.next;
        ListNode first1=dummy.next;
        ListNode end=dummy.next;
        for(int i=0;i<k-1;i++){
            if(end.next==null){
                return first;
            }
            end=end.next;
        }
        ListNode anext=end.next;
        end.next=null;
        ListNode prev=null;
        ListNode next=null;
        while(first!=null){
            next=first.next;
            first.next=prev;
            prev=first;
            first=next;
        }
        head.next=end;
        first1.next=reverseKGroup(anext,k);
        return dummy.next;
    }
}

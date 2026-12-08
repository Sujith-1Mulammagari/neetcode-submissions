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
    public ListNode reverse(ListNode suj)
    {
        ListNode result=null;
        // ListNode s=result;
        while(suj!=null)
        {
            ListNode temp=suj.next;
            suj.next=result;
            result=suj;
            suj=temp;
        }
        return result;
    }
    public void reorderList(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode rev=reverse(slow.next);
        slow.next=null;

        ListNode ref=head;
        while(rev!=null)
        {
            ListNode temp=ref.next;
            ListNode temp1=rev.next;
            ref.next=rev;
            // rev=rev.next;
            ref=ref.next;
            ref.next=temp;
            ref=temp;
            rev=temp1;
        }
        // return head;
    }
}

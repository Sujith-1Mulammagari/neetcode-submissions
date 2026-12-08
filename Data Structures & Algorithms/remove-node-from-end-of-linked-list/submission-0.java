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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int size=1;
        while(temp.next!=null)
        {
            size++;
            temp=temp.next;
        }
        if(size==n){
            return head.next;
        }
        ListNode temp1=head;
        for(int i=0;i<size-n-1;i++)
        {
            temp1=temp1.next;
        }
        temp1.next=temp1.next.next;
        return head;
        // while(temp!=null){
        //     size++;
        //     temp=temp.next;
        // }
        // ListNode head1=head;
        // ListNode temp1=head1;
        // for(int i=0;i<size-1-n;i++)
        // {
        //     temp1=temp1.next;
        // }
        // // temp1=temp1.next.next;
        // return head1;
    }
}

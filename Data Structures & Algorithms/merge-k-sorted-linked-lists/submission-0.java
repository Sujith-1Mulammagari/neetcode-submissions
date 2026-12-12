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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode result=new ListNode(0);
        ListNode temp=result;
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b) -> a.val-b.val);
        for(ListNode i:lists)
        {
            // pq.offer(i);
            if(i!=null){
                pq.offer(i);
            }
        }
        while(pq.size()!=0){
            ListNode new1=pq.poll();
            temp.next=new1;
            temp=temp.next;
            if(new1.next!=null){
                pq.offer(new1.next);
            }
        }
        return result.next;
    }
}

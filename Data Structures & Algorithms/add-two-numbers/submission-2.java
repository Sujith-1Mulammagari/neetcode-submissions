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
        ListNode result=new ListNode(0);
        ListNode temp=result;
        int carry=0;
        while(l1!=null && l2!=null){
            int sum=l1.val+l2.val+carry;
            if(sum>9){
                carry=1;
                sum%=10;
            }
            else{
                carry=0;
            }
            ListNode val=new ListNode(sum);
            temp.next=val;
            temp=temp.next;
            l1=l1.next;
            l2=l2.next;
        }
        while(l1!=null){
            int sum=l1.val+carry;
            if(sum>9){
                carry=1;
                sum%=10;
            }
            else{
                carry=0;
            }
            ListNode val=new ListNode(sum);
            temp.next=val;
            temp=temp.next;
            l1=l1.next;
        }
        while(l2!=null){
            int sum=l2.val+carry;
            if(sum>9){
                carry=1;
                sum%=10;
            }
            else{
                carry=0;
            }
            ListNode val=new ListNode(sum);
            temp.next=val;
            temp=temp.next;
            l2=l2.next;
        }
        if(carry!=0){
            temp.next=new ListNode(1);
        }
        return result.next;
        
        
        
        
        
        







        
        
        
        
        
        // int i=1;
        // long a=0,b=0;
        // ListNode temp1=l1;
        // ListNode temp2=l2;
        // while(temp1!=null)
        // {
        //     a+=(temp1.val*i);
        //     i*=10;
        //     temp1=temp1.next;
        // }
        // i=1;
        // while(temp2!=null)
        // {
        //     b+=(temp2.val*i);
        //     i*=10;
        //     temp2=temp2.next;
        // }
        // a+=b;
        // ListNode result=new ListNode(0);
        // if(a==0){
        //     return result;
        // }
        // ListNode temp=result;
        // while(a!=0){
        //     ListNode copy=new ListNode((int)a%10);
        //     temp.next=copy;
        //     temp=temp.next;
        //     a=a/10;
        // }
        // return result.next;
    }
}

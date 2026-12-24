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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;

        ListNode slow=head;
        ListNode fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        
        ListNode second = slow.next;
        slow.next = null;


        ListNode prev=null;
        ListNode current=second;
        
        while(current!=null){
            ListNode next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        ListNode firsthalf=head;
        ListNode secondhalf=prev;
        while(firsthalf!=null && secondhalf!=null ){
            ListNode temp1=firsthalf.next;
            ListNode temp2=secondhalf.next;
            secondhalf.next=firsthalf.next;
            firsthalf.next=secondhalf;
            firsthalf=temp1;
            secondhalf=temp2;
            
        }
     
    }
}
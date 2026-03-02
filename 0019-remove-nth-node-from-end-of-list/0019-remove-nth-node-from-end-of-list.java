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
        ListNode cur=head;
        int i=0;
        while(cur!=null){
            cur=cur.next;
            i++;
        }
        if(i==n) return head.next;

        int size=i-n;
        cur=head;
        for(int j=1;j<size;j++){
            cur=cur.next;
        }
        cur.next=cur.next.next;
        return head;
    }
}
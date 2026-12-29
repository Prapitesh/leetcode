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
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0||head==null||head.next==null){
            return head;
        }
        int le=0;
        ListNode te=head;
        while(te!=null){
            le++;
            te=te.next;
        }
        k=k%le;
        ListNode t=head;
        int st=le-k;
        for(int i=1;i<st;i++){
            t=t.next;
        }
        ListNode l=t;
        while(l.next!=null){
            l=l.next;
        }
        l.next=head;
        ListNode ne=t.next;
        t.next=null;
        return ne;
    }
}
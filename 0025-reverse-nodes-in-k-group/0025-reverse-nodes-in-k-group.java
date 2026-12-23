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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode nextNode=null;
        ListNode prevLast=null;
        while(temp!=null){
            ListNode kth=findKth(temp,k);
            if(kth==null){
                if(prevLast!=null){
                    prevLast.next=temp;
                }
                break;
            }
             nextNode = kth.next;
            kth.next=null;
            reverseLL(temp);
            if(temp==head){
                head=kth;

            }else{
                prevLast.next=kth;
                
            }
            prevLast=temp;
            temp=nextNode;
        }
        return head;
    }
    public ListNode findKth(ListNode temp,int k){
        k=k-1;
        while(temp!=null && k>0){
            k--;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseLL(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode prev=null;
        ListNode curr=head;
        while(curr !=null){
            ListNode temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
}
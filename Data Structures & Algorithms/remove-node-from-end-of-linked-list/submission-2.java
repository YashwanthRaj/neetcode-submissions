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

        ListNode dummyNode = new ListNode();
        dummyNode.next = head;

        ListNode lNode = dummyNode;

        ListNode rNode = head;

        for(int i = 0; i < n; i++){
            rNode = rNode.next;
        }

        while(rNode != null){
            lNode = lNode.next;
            rNode = rNode.next;
        }

        ListNode temp = lNode;
        temp = temp.next;
        temp = temp.next;
        lNode.next = temp;

        return dummyNode.next;

    }
}

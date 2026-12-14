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
    public boolean hasCycle(ListNode head) {

        if(head == null){
            return false;
        }

        ListNode node1 = head;
        ListNode node2 = head;

        while(true){
            if(node1.next == null){
                return false;
            }

            node1 = node1.next;
            
            ListNode temp = node2;
            if(temp.next == null){
                return false;
            }
            temp = temp.next;
            if(temp.next == null){
                return false;
            }
            temp = temp.next;


            node2 = temp;

            if(node1 == node2){
                return true;
            }

        }
        
    }
}

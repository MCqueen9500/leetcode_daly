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
        if(head == null){
            return head;
        }
        int len = 0;
        ListNode temp = head;
        while(temp.next != null){
            len++;
            temp = temp.next;
        }
        len++;
        temp.next = head;
        int breaking_idx = k < len ? len - k : len - (k%len);
        int i = 1;
        ListNode temp_2 = head;
        while(i < breaking_idx){
            temp_2 = temp_2.next;
            i++;
        }
        head = temp_2.next;
        temp_2.next = null;
        return head;
    }
}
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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode start = list1;
        ListNode end = list1;
        b = b +1;
        while(a > 1 || b > 1) {
            while(a-->1) {
                start = start.next;
            }
            while(b-- >1) {
                end = end.next;
            }
        }
        ListNode temp = list2;
        ListNode end2 = list2;
        while(temp.next != null) {
            temp = temp.next;
            end2 = temp;
        }
        start.next = list2;
        end2.next = end.next;

        return list1;
        
    }
}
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
    public ListNode partition(ListNode head, int x) {
        //Brute Force With TC = O(3n)
        // if(head == null) {
        //     return null;
        // }
        // ListNode curr = head;
        // List<Integer> l = new ArrayList<>();
        // while(curr != null) {
        //     if(curr.val < x) {
        //         l.add(curr.val);
        //     }
        //     curr = curr.next;
        // }
        // curr = head;
        // while(curr != null) {
        //     if(curr.val >= x) {
        //         l.add(curr.val);
        //     }
        //     curr = curr.next;
        // }
        // curr = head;
        // int idx = 0;
        // while(curr != null) {
        //     curr.val = l.get(idx++);
        //     curr = curr.next;
        // }
        // return head;

        if(head == null) {
            return null;
        }

        ListNode smallDummy = new ListNode(0);
        ListNode small = smallDummy;

        ListNode largeDummy  = new ListNode(0);
        ListNode large = largeDummy;

        ListNode curr = head;

        while(curr != null) {

            if(curr.val < x) {
                small.next = curr;
                small = small.next;
            }else{
                large.next = curr;
                large = large.next;
            }
            curr = curr.next;
        }

        small.next = largeDummy.next;
        large.next = null; //Beacuse 5->2 int the first Link SO We Need To MAke It As null
        return smallDummy.next;
    }
}
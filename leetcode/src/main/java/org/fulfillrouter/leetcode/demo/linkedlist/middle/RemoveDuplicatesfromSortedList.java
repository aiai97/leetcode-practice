package org.fulfillrouter.leetcode.demo.linkedlist.middle;

class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}

// easy
public class RemoveDuplicatesfromSortedList {

    // no need to keep references to dummy node because the reference to head is kept
    public ListNode deleteDuplicates(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null){
            ListNode nextNode = fast.next;
            if(slow.val == fast.val){
                slow.next = nextNode;
            }else{
                slow.next = fast;
                slow = slow.next;
            }
            fast = fast.next;
        }
        return head;
    }
    public ListNode deleteDuplicates1(ListNode head) {
        if(head == null) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = head;
        while(curr != null && curr.next != null){
            ListNode nextNode = curr.next;
            if(curr.val == nextNode.val){
                curr.next = nextNode.next;
            }else{
                curr = curr.next;
            }
        }
        return dummy.next;
    }
}
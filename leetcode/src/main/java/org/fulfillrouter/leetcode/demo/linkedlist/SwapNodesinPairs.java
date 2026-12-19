package org.fulfillrouter.leetcode.demo.linkedlist;

//https://leetcode.com/problems/swap-nodes-in-pairs/
public class SwapNodesinPairs {
}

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

// Passed, but I need to do it again
class Solution2 {

    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode curr = head;
        while(curr != null && curr.next != null){
            ListNode nextNode = curr.next;
            ListNode nextLoopNode = curr.next.next;
            prev.next = nextNode;
            nextNode.next = curr;
            curr.next = nextLoopNode;
            prev = curr;
            curr = nextLoopNode;
        }

        return dummy.next;
    }
    public ListNode swapPairs1(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode dummyNode = new ListNode(0);
        dummyNode.next = head;

        ListNode prevNode = dummyNode;
        ListNode currNode = head;
        while(currNode != null && currNode.next != null){
            ListNode nextNode = currNode.next;
            ListNode nextLoopNode = currNode.next.next;

            // 0-> 1-> 2-> 3->4
            // 2-> 1-> 3 -> 4
            prevNode.next = nextNode;
            nextNode.next = currNode;
            currNode.next = nextLoopNode;

            prevNode = currNode;
            currNode = nextLoopNode;
        }
        return dummyNode.next;
    }
}
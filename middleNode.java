876. Middle of the Linked List
Given the head of a singly linked list, return the middle node of the linked list. If there are two middle nodes, return the second middle node.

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
    public ListNode middleNode(ListNode head) {
        int count=0;
        ListNode current = head;
        while(current!=null){
            count++;
            current=current.next;         
        }
        current = head;
        int mid=0;
        if(count%2!=0){
            mid = (count+1)/2;
            int oddCount=0;
            while(oddCount<mid-1){
                oddCount++;
                current=current.next;               
            }
        }
        else{
            mid = (count/2) + 1;
            int eveCount=0;
            while(eveCount<mid-1){
                eveCount++;
                current=current.next;               
            }
        }
        return current;
    }
}
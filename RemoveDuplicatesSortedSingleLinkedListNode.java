public class RemoveDuplicatesSortedSingleLinkedListNode {
/*
    Given the head of a sorted linked list, delete all duplicates such that each element appears only once. Return the linked list sorted as well.
*/
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(1);
//        head.next.next.next = new ListNode(3);
//        head.next.next.next.next = new ListNode(3);
        deleteDuplicates(head);
    }

    public static ListNode deleteDuplicates(ListNode head) {

        ListNode current = head;
        while(current!=null){
            if(current.next!=null){
                if(current.val==current.next.val){
                    current.next=current.next.next;
                }
                else{
                    current=current.next;
                }
            }
            else{
                current=current.next;
            }

        }
        return head;
    }
}
/**
 * Definition for singly-linked list. */
 class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }


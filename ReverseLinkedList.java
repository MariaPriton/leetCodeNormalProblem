public class ReverseLinkedList {


    public static void main(String[] args){
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(3)));
        System.out.println(list1.val);
        System.out.println(list1.next.val);
        reverseList(list1);

        reverseListGiven(list1);

        reverseList(list1);

    }

    public static ListNode reverseList(ListNode head) {

        ListNode next = null;
        while (head!=null){
            ListNode nextNode  = head.next; // Keep the value of the next node here if we assing the head the flow will affect so assing the nest value for the continutiy
            head.next = next;
            next = head;
            head=nextNode;
        }
        return next;
    }


//    Correct Solutions
public static ListNode reverseListGiven(ListNode head) {
    ListNode prev = null;
    ListNode current = head;
    while (current != null) {
        ListNode nextNode = current.next; // save next
        current.next = prev;              // reverse pointer
        prev = current;                   // move prev forward
        current = nextNode;               // move current forward
    }
    return prev; // new head
}

}

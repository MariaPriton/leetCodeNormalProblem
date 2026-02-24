public class RemoveLinkedListElements {
    public static void main(String[] args) {
        ListNode head = new ListNode(1,
                new ListNode(2,
                        new ListNode(6,
                                new ListNode(3,
                                        new ListNode(4,
                                                new ListNode(5,
                                                        new ListNode(6, null)
                                                )
                                        )
                                )
                        )
                )
        );
        System.out.println(removeElements(head,6));
    }

    public static ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode temp = head;
        while(temp.next!=null){
//            Here you cant change value in the current node when you are in
            if(temp.next.val==val){
                temp.next=temp.next.next;
            }
            else{
                temp=temp.next;
            }
        }
        return  dummy.next;
    }



}

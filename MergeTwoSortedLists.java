public class MergeTwoSortedLists {
    
    public static void main(String[] args){
//        // list1 = [1,2,4]
////        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4)));
////
////        // list2 = [1,3,4]
////        ListNode list2 = new ListNode(1, new ListNode(3, new ListNode(4)));


        // list1 = [1]
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4)));

        // list2 = [1,3,4]
        ListNode list2 = null;
        mergeTwoLists(list1, list2);
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode parent = new ListNode(-1);

//        This one is for moving the node to forward for set the
        ListNode temp=parent;
        while (list1!=null || list2!=null){
            if((list1==null && list2!=null) ){
                temp.next=list2;
                temp=temp.next;
                list2=list2.next;
            } else if ((list1!=null && list2==null)) {
                temp.next=list1;
                temp=temp.next;
                list1=list1.next;
            } else if ((list1.val>list2.val)) {
                temp.next=list2;
                temp=temp.next;
                list2=list2.next;
            } else{
                temp.next=list1;
                temp=temp.next;
                list1=list1.next;
            }
        }
        return parent.next;
    }
}

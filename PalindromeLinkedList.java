public class PalindromeLinkedList {

    public static void main(String[] args) {
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(2)));
        System.out.println(isPalindrome(list1));

    }

    public static boolean isPalindrome(ListNode head) {
        StringBuilder str = new StringBuilder();
        while (head!=null){
            str.append(head.val);
            head=head.next;
        }
        return str.toString().equalsIgnoreCase(str.reverse().toString());
    }
}

public class PalindromeNumber {

    public static void main(String[] args) {
        isPalindrome(121);
        System.out.println(isPalindrome(121));
    }


    public static boolean isPalindrome(int x) {
        int target = x;
        if(0>x){
            return false;
        }
        int value=0;
        while (x!=0){
           int re = x%10;
           value=value*10+re;
            x=x/10;
        }
        return value==target?true:false;
    }
}

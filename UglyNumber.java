public class UglyNumber {
    /*An ugly number is a positive integer which does not have a prime factor other than 2, 3, and 5.*/

    public static void main(String[] args) {
        Long value = -23l;
        System.out.println(Math.abs(value));

        long value1 = -233l;
        System.out.println(Math.abs(value1));
        System.out.println(isUgly(18));
    }

    public static boolean isUgly(int n) {
        if(n<=0){
            return false;
        } else {
            return checkUgly(n);
        }
    }

    public static boolean checkUgly(int n){
        if(n<6){
            return true;
        }
        else {
            if(n%2==0){
                int ans = n/2;
                return checkUgly(ans);
            }
            else if (n%3==0) {
                int ans = n/3;
                return checkUgly(ans);
            } else if (n%5==0) {
                int ans = n/5;
                return checkUgly(ans);
            }
            else{
                return false;
            }
        }


    }
}

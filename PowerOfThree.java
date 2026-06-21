import java.util.stream.IntStream;

public class PowerOfThree {

    public boolean isPowerOfThree(int n) {
        if (n <= 0) return false;
        while (n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }


    public boolean isPowerOfThreeUsingStream(int n) {
        return IntStream.iterate(n,val->val>1,val->val/3).allMatch(value -> value%3==0);
    }


    public static void main(String[] args) {
        PowerOfThree obj = new PowerOfThree();
        System.out.println(obj.isPowerOfThree(1));   // true
        System.out.println(obj.isPowerOfThree(3));   // true
        System.out.println(obj.isPowerOfThree(9));   // true
        System.out.println(obj.isPowerOfThree(10));  // false
        System.out.println(obj.isPowerOfThree(27));  // true
        System.out.println(obj.isPowerOfThreeUsingStream(27));
        System.out.println(obj.isPowerOfThreeUsingStream(28));

    }
}

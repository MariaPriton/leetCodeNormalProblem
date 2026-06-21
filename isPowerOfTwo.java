import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class isPowerOfTwo {

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(34));
        System.out.println(isPowerOfTwoUsingStream(34));


    }

    public static boolean isPowerOfTwo(int n) {
        while(n!=1){
            if(n%2!=0){
                return false;
            }
            n=n/2;
        }
        return true;
    }


    public static boolean isPowerOfTwoUsingStream(int n) {
        if (n <= 0) return false; // handle non-positive numbers

        return IntStream.iterate(n, val -> val > 1, val -> val / 2)
                .allMatch(val -> val % 2 == 0);
    }

}

import java.time.LocalDateTime;
import java.util.stream.IntStream;

public class PowerofTwo {

    public static void main(String[] args) {
        System.out.println(LocalDateTime.now());
        System.out.println(isPowerOfTwo(8));
        System.out.println(LocalDateTime.now());
        System.out.println(isPowerOfTwoUsingStream(8));
        System.out.println(LocalDateTime.now());

    }
    public static boolean isPowerOfTwo(int n) {
        long val =1;
        while (n>=val){
            if (n==val){
                return true;
            }
            else{
                val=val*2;
            }
        }

        return false;
    }


    public static boolean isPowerOfTwoUsingStream(int n) {
        return IntStream.iterate(n,value -> value>1,con->con/2).allMatch(con->con%2==0);
    }


    /*public boolean isPowerOfTwo(int n) {
        // must be positive and only one bit set
        return n > 0 && (n & (n - 1)) == 0;
    }*/


}

public class ReverseInteger {
    public static void main(String[] args) {


        System.out.println(reverse(96463351));

    }
    public static int reverse(int x) {
        StringBuilder stringBuilder = new StringBuilder(String.valueOf(x));
        Integer reversedInteger = Integer.valueOf(stringBuilder.reverse().toString());
        return x<0? reversedInteger*-1:reversedInteger;
    }
}

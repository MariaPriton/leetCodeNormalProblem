public class PowerofTwo {

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(1073741825));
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


}

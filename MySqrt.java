public class MySqrt {
    public static void main(String[] args) {
       int sqrt = mySqrt(2147483647);
       System.out.println(sqrt);
//       Note: If multiply exceeded the int limit the answer will be negative
    }

    public static  int mySqrt(int x) {

//        Short Way
//        return (int) Math.sqrt(x);

//        This is not workout for Big int
        if (x < 2) return x;
        long i = 46339;
        while (i!=0){
            long multiply =i*i;
            if(multiply>x){
                return (int) (i-1);
            }
            if(multiply==x){
                return (int) i;
            }
            i++;
        }
        return (int) (i-1);

//Efficient Code
//        if (x < 2) return x;
//
//        int left = 1, right = x / 2, ans = 0;
//        while (left <= right) {
//            int mid = left + (right - left) / 2;
//            long sq = (long) mid * mid; // use long to avoid overflow
//
//            if (sq == x) {
//                return mid;
//            } else if (sq < x) {
//                ans = mid;       // possible answer
//                left = mid + 1;  // search higher
//            } else {
//                right = mid - 1; // search lower
//            }
//        }
//        return ans;
      }
}

import java.util.stream.IntStream;

public class ValidPerfectSquare {

    /*367. Valid Perfect Square
Easy
Topics
premium lock icon
Companies
Given a positive integer num, return true if num is a perfect square or false otherwise.

A perfect square is an integer that is the square of an integer. In other words, it is the product of some integer with itself.

You must not use any built-in library function, such as sqrt.

 */
    public boolean isPerfectSquare(int num) {
        if (num < 1) return false;

        long left = 1, right = num; // use long to avoid overflow
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long square = mid * mid;

            if (square == num) {
                return true;
            } else if (square < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }


    public static boolean isPerfectSquareUsingStream(int num) {
        if (num < 1) return false;

        int sqrt = (int) Math.sqrt(num);

        return IntStream.rangeClosed(1, sqrt)
                .anyMatch(i -> i * i == num);
    }


    public static void main(String[] args) {
        ValidPerfectSquare obj = new ValidPerfectSquare();
        System.out.println(obj.isPerfectSquare(16));  // true
        System.out.println(obj.isPerfectSquare(14));  // false
        System.out.println(obj.isPerfectSquare(1));   // true
        System.out.println(obj.isPerfectSquare(808201)); // true (899²)
        System.out.println(obj.isPerfectSquareUsingStream(808201));
    }
}

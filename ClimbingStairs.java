import java.util.stream.Stream;

public class ClimbingStairs {
    public static void main(String[] args) {
        System.out.println(getPossiblitytoClimb(4)); // Output: 5
        System.out.println(getPossiblitytoClimb(5)); // Output: 8
        System.out.println(getPossiblitytoClimb(6)); // Output: 13
        System.out.println(getPossiblitytoClimb(7)); // Output: 21
        System.out.println(getPossiblitytoClimb(2)); // Output: 21
        System.out.println(getPossiblitytoClimbUSingStream(4));

    }
/*  ✨ What is the Fibonacci Sequence?
    Definition: A sequence defined by 𝐹 0 = 0 , 𝐹 1 = 1 , and for 𝑛 ≥ 2 , 𝐹 𝑛 = 𝐹 𝑛 − 1 + 𝐹 𝑛 − 2 .
    First few terms: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, …
    Pattern: Each number is built from the two before it.*/

    public static int getPossiblitytoClimb(int n){
        if (n == 0 || n == 1) {
            return 1;
        }

        int prev1 = 1; // ways to reach step 1
        int prev2 = 1; // ways to reach step 0
        int current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2; // recurrence relation
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }

    public static int getPossiblitytoClimbUSingStream(int n) {
        return Stream.iterate(new int[]{1, 1},
                        arr -> new int[]{arr[1], arr[0] + arr[1]})
                .limit(n + 1)   // generate up to step n
                .reduce((first, second) -> second) // take the last pair
                .get()[0];      // the number of ways at step n
    }

}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KadaneAlgorithmSubArray {
    public static void main(String[] args) {


        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int[] subarray = maxSubArray(nums);

        int sum = Arrays.stream(subarray).sum();
        System.out.println("Maximum Subarray Sum: " + sum);
        System.out.println("Subarray: " + Arrays.toString(subarray));
        System.out.println(maxSubArrayMax(nums));
        /*
        * 🔹 Step-by-Step Example
Array: [-2, 1, -3, 4, -1, 2, 1, -5, 4]

Start: current_sum = 0, max_sum = -∞

Process each element:

-2: current_sum = -2 → reset to 0

1: current_sum = 1 → max_sum = 1

-3: current_sum = -2 → reset to 0

4: current_sum = 4 → max_sum = 4

-1: current_sum = 3

2: current_sum = 5 → max_sum = 5

1: current_sum = 6 → max_sum = 6

-5: current_sum = 1

4: current_sum = 5

Final result: max_sum = 6, subarray [4, -1, 2, 1].*/

    }


    public static int[] maxSubArray(int[] nums) {
        int maxSoFar = nums[0];
        int currentSum = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i; // start new subarray
            } else {
                currentSum += nums[i]; // extend current subarray
            }

            if (currentSum > maxSoFar) {
                maxSoFar = currentSum;
                start = tempStart;
                end = i;
            }
        }

        // Extract the subarray
        return Arrays.copyOfRange(nums, start, end + 1);
    }

    public static int maxSubArrayMax(int[] nums) {
        int maxSoFar = nums[0];   // best sum found so far
        int currentSum = nums[0]; // current running sum

        for (int i = 1; i < nums.length; i++) {
            // either extend the current subarray or start new from nums[i]
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }

        return maxSoFar;
    }
}

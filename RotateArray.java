import java.util.Arrays;

public class RotateArray {
    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // normalize k

        // Step 1: reverse entire array
        reverse(nums, 0, n - 1);

        // Step 2: reverse first k elements
        reverse(nums, 0, k - 1);

        // Step 3: reverse remaining elements
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        rotate(nums, k);
        System.out.println("Rotated Array: " + Arrays.toString(nums));

        /*🧩 Algorithm (Reverse Approach)
Normalize k

Since rotating by array length n brings it back to the same state, set k = k % n.

Reverse entire array

Reverse the whole array.

Reverse first k elements

Reverse the first k elements.

Reverse remaining n-k elements

Reverse the last n-k elements.

This works because reversing segments reorders them into the rotated arrangement.

✅ Example Dry Run
Input: [1,2,3,4,5,6,7], k = 3

Step 1: Reverse entire array → [7,6,5,4,3,2,1]

Step 2: Reverse first 3 → [5,6,7,4,3,2,1]

Step 3: Reverse last 4 → [5,6,7,1,2,3,4]
Output: [5,6,7,1,2,3,4]*/
    }
}

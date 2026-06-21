public class TrappingRainWater {
    public static int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int result = trap(height);
        System.out.println("Trapped Rain Water: " + result);

        /*🧩 Algorithm Steps
Initialize pointers

left = 0, right = n - 1 (start and end of the array).

leftMax = 0, rightMax = 0 (track the highest walls seen so far).

water = 0 (total trapped water).

Iterate while left < right

Compare height[left] and height[right].

If height[left] < height[right]:

If height[left] >= leftMax, update leftMax.

Else, add leftMax - height[left] to water.

Move left++.

Else:

If height[right] >= rightMax, update rightMax.

Else, add rightMax - height[right] to water.

Move right--.

End condition

When pointers meet, the loop stops.

water contains the total trapped rainwater.

✅ Example Dry Run
Input: [0,1,0,2,1,0,1,3,2,1,2,1]

At each step, water accumulates in valleys between taller bars.

Final result: 6.*/
    }
}

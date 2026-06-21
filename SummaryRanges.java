import java.util.*;

public class SummaryRanges {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums.length == 0) return result;

        int start = nums[0]; // start of current range

        for (int i = 1; i < nums.length; i++) {
            // If current number is not consecutive
            if (nums[i] != nums[i - 1] + 1) {
                // Close the current range
                if (start == nums[i - 1]) {
                    result.add(String.valueOf(start));
                } else {
                    result.add(start + "->" + nums[i - 1]);
                }
                // Start new range
                start = nums[i];
            }
        }

        // Handle the last range
        if (start == nums[nums.length - 1]) {
            result.add(String.valueOf(start));
        } else {
            result.add(start + "->" + nums[nums.length - 1]);
        }

        return result;
    }

    public static void main(String[] args) {
        SummaryRanges obj = new SummaryRanges();
        System.out.println(obj.summaryRanges(new int[]{0,1,2,4,5,7}));
        System.out.println(obj.summaryRanges(new int[]{0,2,3,4,6,8,9}));
        System.out.println(obj.summaryRanges(new int[]{}));
        System.out.println(obj.summaryRanges(new int[]{-1}));
    }
}

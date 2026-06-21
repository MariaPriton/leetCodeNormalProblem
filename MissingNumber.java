import java.util.Arrays;
import java.util.stream.IntStream;

public class MissingNumber {

    /*268. Missing Number
Attempted
Easy
Topics
premium lock icon
Companies
Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.



Example 1:

Input: nums = [3,0,1]

Output: 2

Explanation:

n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.

Example 2:*/

    public static void main(String[] args) {
        int[] in = {5,6,7,1,2,3};
        System.out.println(missingNumber(in));
        System.out.println(missingNumberUsingStream(in));
    }

    public static int missingNumber(int[] nums) {
        Arrays.sort(nums);
        Integer valueToStart = nums[0];
        for(int i=0;i<nums.length;i++){
            if(valueToStart!=nums[i]){
                return valueToStart;
            }
            valueToStart++;
        }
        return valueToStart;
    }

    public static int missingNumberUsingStream(int[] nums) {
        Arrays.sort(nums); // ensure sorted order

        int start = nums[0];

        return IntStream.range(0, nums.length)
                .filter(i -> nums[i] != start + i)
                .map(i -> start + i)
                .findFirst()
                .orElse(start + nums.length);
    }

}

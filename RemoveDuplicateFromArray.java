import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateFromArray {
    public static void main(String[] args){
        int[] nums = {1,1,2};
        int result = removeDuplicates(nums);
        System.out.println("Unique count: " + result);
    }
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int k = 1; // index for unique elements
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
//        List<Integer> list=Arrays.stream(nums).boxed().toList();
//        System.out.println(list.stream().distinct().toList());
//        return list.stream().distinct().toList().size();
    }

}

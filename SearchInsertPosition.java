import java.util.Arrays;

public class SearchInsertPosition {
    public static void main(String[] args) {

    }

    public static int searchInsert(int[] nums, int target) {
        int index = Arrays.stream(nums).boxed().toList().indexOf(target);
        if (index!=-1){
            return index;
        }
        else {
            for(int i=0; i< nums.length;i++){
                index=i;
                if(target<nums[i]) {
                    return index;

                }
            }
            return index+1;
        }

    }


//    EffieientCode
//public static int searchInsert(int[] nums, int target) {
//    int left = 0, right = nums.length - 1;
//
//    while (left <= right) {
//        int mid = left + (right - left) / 2;
//
//        if (nums[mid] == target) {
//            return mid; // found exact match
//        } else if (nums[mid] < target) {
//            left = mid + 1; // search right half
//        } else {
//            right = mid - 1; // search left half
//        }
//    }
//
//    // if not found, left will be the insert position
//    return left;
//}
}

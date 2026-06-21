import java.util.*;
import java.util.stream.Collectors;

public class MajorityElement {

    public static void main(String[] args) {
        int[] nums = {2,2,1,1,2,2,1};



        System.out.println(Arrays.stream(nums).boxed()
                .collect(Collectors.groupingBy(Integer::intValue,Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey));
        System.out.println(majorityElement(nums));

    }

    public static int majorityElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int val = nums[i];
            int count = 0;
            if (!map.containsKey(val)){
                for(int j=i;j<nums.length;j++){
                    if (nums[i]==nums[j]){
                        count++;
                    }
                }
                map.put(val,count);
            }
        }

        return map.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
    }
}

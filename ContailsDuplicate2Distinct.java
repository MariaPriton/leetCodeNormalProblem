import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ContailsDuplicate2Distinct {

    public static void main(String[] args) {
        int[] in ={1,2,3,3,4,5,6,6};
        System.out.println(containsNearbyDuplicate(in,1));
    }


    public static boolean containsNearbyDuplicate(int[] nums, int k) {

        return Arrays.stream(nums)              // nums is int[]
                .boxed()                   // convert IntStream -> Stream<Integer>
                .collect(Collectors.groupingBy(
                        Integer::intValue,   // group by the number itself
                        Collectors.counting()  // count occurrences
                )).entrySet().stream().filter(i->i.getKey().equals(Integer.valueOf(k)) && i.getValue()==2).toList().isEmpty();
    }
}

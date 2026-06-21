import java.util.Arrays;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] i = {1,2,3,4,5,6,7,7};
        System.out.println(containsDuplicate(i));

        Boolean status = Arrays
                .stream(i)
                .boxed()
                .collect(Collectors.groupingBy(Integer::intValue, Collectors.counting()))
                .entrySet().stream().filter(j -> j.getValue() > 1).toList().isEmpty()?Boolean.FALSE:Boolean.TRUE;
        System.out.println(status);
        TreeMap data = Arrays.stream(i).boxed().collect(Collectors.groupingBy(Integer::intValue, TreeMap::new,Collectors.counting()));
        System.out.println(data);
    }

    public static boolean containsDuplicate(int[] nums) {
        for(int i=0;i< nums.length;i++){
            for(int j=i+1;j< nums.length;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false ;
    }
}

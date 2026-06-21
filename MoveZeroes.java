import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class MoveZeroes {

    public static void main(String[] args){
        int[] in ={0,1,0,3,12,2,11,23};
        int[] out = moveZeroesStream(in);
        Arrays.stream(out).forEach(i->System.out.println(i));
    }

    public static int[] moveZeroesStream(int[] nums) {
        int[] nonZeros = Arrays.stream(nums).filter(n -> n != 0).toArray();
        int[] zeros = new int[nums.length - nonZeros.length];
        return IntStream.concat(Arrays.stream(nonZeros), Arrays.stream(zeros)).toArray();
    }

}

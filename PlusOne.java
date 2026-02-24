import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlusOne {
    public static void main(String[] args) {
        int[] nums = {98};
        int [] data =plusOne(nums);
    }
    public static int[] plusOne(int[] digits) {
//        This is nor workout for big array
     /*   StringBuilder numeric= new StringBuilder();
       for (int i :digits){
           numeric.append(i);
       }
       String addedNumeric = String.valueOf(Integer.valueOf(numeric.toString())+1);
        return Arrays.stream(addedNumeric.split("")).mapToInt(s->Integer.valueOf(s)).toArray();*/

        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }


        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }
}

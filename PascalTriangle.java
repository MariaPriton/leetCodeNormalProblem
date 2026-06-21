import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PascalTriangle {

    public static void main(String[] args) {

        System.out.println(generate(4));
        System.out.println(generateUsingStreamOptimizedUsingStream1(4));
        System.out.println(generateUsingStream2(4));

    }
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i =0;i<numRows;i++){
            List<Integer> list = new ArrayList<>();
            for(int j = 0;j<=i;j++){

                if(j==0 || j==i){
                    list.add(1);
                }
                else {
                    List<Integer> data = result.get(i-1);
                    list.add(data.get(j-1)+data.get(j));
                }

            }
            result.add(list);
        }
        return result;
    }

    public static List<List<Integer>> generateUsingStreamOptimizedUsingStream1(int numRows) {
        List<List<Integer>> result = new ArrayList<>();

        IntStream.range(0, numRows).forEach(i -> {
            List<Integer> row = IntStream.rangeClosed(0, i)
                    .mapToObj(j -> (j == 0 || j == i)
                            ? 1
                            : result.get(i - 1).get(j - 1) + result.get(i - 1).get(j))
                    .collect(Collectors.toList());
            result.add(row);
        });

        return result;
    }


    public static List<List<Integer>> generateUsingStream2(int numRows) {
        return IntStream.range(0, numRows)
                .mapToObj(i -> IntStream.rangeClosed(0, i)
                        .mapToObj(j -> (j == 0 || j == i)
                                ? 1
                                : generateUsingStream2(i).get(i - 1).get(j - 1)
                                + generateUsingStream2(i).get(i - 1).get(j))
                        .collect(Collectors.toList()))
                .collect(Collectors.toList());
    }


}

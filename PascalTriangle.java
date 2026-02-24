import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {

    public static void main(String[] args) {

        System.out.println(generate(4));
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
}

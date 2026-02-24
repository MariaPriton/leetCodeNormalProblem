import java.util.ArrayList;
import java.util.List;

public class PascalsTriangleII {
    public static void main(String[] args) {

        System.out.println(getRow(3));
    }

    public static List<Integer> getRow(int rowIndex) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0;i<=rowIndex;i++){
            List<Integer> sub = new ArrayList<>();
            for (int j =0; j<=i;j++){
                if (j==0 || i==j){
                    sub.add(1);
                }
                else{
                    List<Integer> data = result.get(i-1);
                    sub.add(data.get(j-1)+ data.get(j));
                }
            }
            result.add(sub);
        }
        return result.getLast();
    }
}

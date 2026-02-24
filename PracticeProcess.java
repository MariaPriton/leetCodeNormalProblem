import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PracticeProcess {
    public static void main(String[] args) {
        List<Integer> list = List.of(23,89,80);
        Stream<Integer> stream = list.stream();
        System.out.println(stream);
        Stream<Integer> streamSort = stream.sorted();
        System.out.println(streamSort);
        List<Integer> listSort = streamSort.collect(Collectors.toList());
//        For Asc List
        System.out.println(listSort);
//        For Desc


    }

}

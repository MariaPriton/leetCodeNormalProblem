import java.util.Comparator;
import java.util.List;

public class LongestString {
    public static void main(String[] args) {
        List<String> in =  List.of("Kavya","Kumaran","Vinit","SanjayKumar","Kavi");
        System.out.println(getLongestString1(in));
        System.out.println(getLongestString2(in));

    }

    public static String getLongestString1(List<String> in){
        return in.stream().max(Comparator.comparingInt(String::length)).orElse("None");
    }

    public static String getLongestString2(List<String> in){
        return in.stream().sorted(Comparator.comparingInt(String::length).reversed()).toList().getFirst();
    }
}

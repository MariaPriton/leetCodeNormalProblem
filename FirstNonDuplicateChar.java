import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonDuplicateChar {

    public static void main(String[] args) {


        String in = "aabbcde";
        System.out.println(getNonDuplicateChar(in));

        String in2 = "aabb";
        System.out.println(getNonDuplicateChar(in2));


        System.out.println(getNonDuplicateCharInEfficient(in));
        System.out.println(getNonDuplicateCharInEfficient(in2));





    }


    public static Character getNonDuplicateChar(String in){

        for(int i=0;i<in.length();i++){
            for(int j=0;j<in.length();j++){
                if(i!=j && in.charAt(i)==in.charAt(j)){
                    break;
                }
                if(j==in.length()-1){
                    return in.charAt(i);
                }
            }
        }
        return null;
    }

    public static Character getNonDuplicateCharInEfficient(String in){

        Character data = in.chars().mapToObj(i->(char) i)
                .collect(Collectors.groupingBy(i->i, LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(( e)->e.getValue()==1).findFirst().map(Map.Entry::getKey).orElse(null);
        return data;
    }






}







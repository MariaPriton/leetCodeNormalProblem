import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;


public class RemoveDuplicate {
    public static void main(String[] args) {
        String in = "MARIA PRITON";
        in = in.strip();
        in = in.replaceAll(" ","");
        System.out.println(removeDuplicateString(in));
        System.out.println(removeDuplicateString1(in));
        System.out.println(removeDuplicateString2(in));
    }


    public static String removeDuplicateString(String input){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<input.length();i++){
            Character ch1 = input.charAt(i);
            for(int j=0;j<input.length();j++){
                Character ch2 = input.charAt(j);
                if(i!=j && ch1.equals(ch2)){
                    break;
                }
                if(j==input.length()-1){
                    sb.append(ch1);
                }
            }
        }
        return sb.toString();
    }

    public static String removeDuplicateString1(String input){
        StringBuilder sb = new StringBuilder();
        Arrays.stream(input.split("")).distinct().forEach(sb::append);
        return sb.toString();
    }

    public static String removeDuplicateString2(String input){
        StringBuilder sb = new StringBuilder();
        Map<String,Long> map = Arrays.stream(input.split("")).collect(Collectors.groupingBy(i->i, LinkedHashMap::new,Collectors.counting()));
        map.entrySet().stream().filter(i->i.getValue()==1).forEach(i->sb.append(i.getKey()));
        return sb.toString();
    }



}

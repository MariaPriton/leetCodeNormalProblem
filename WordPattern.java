import java.util.HashMap;
import java.util.Map;

public class WordPattern {


    public static void main(String[] args) {
        System.out.println(wordPattern("abba","dog cat cat dog"));
    }

    public static boolean wordPattern(String pattern, String s) {
        String[] split = s.split("\\s");
        if(pattern.length()!=split.length){
            return false;
        }

        Map<String,String> data = new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            data.put(String.valueOf(pattern.charAt(i)),split[i]);
            data.put(split[i],String.valueOf(pattern.charAt(i)));
        }

        for(int i=0;i<pattern.length();i++){
            if(!(data.get(String.valueOf(pattern.charAt(i))).equals(split[i]))){
                return false;
            }

        }

        return true;
    }

}

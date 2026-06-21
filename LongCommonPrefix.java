import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LongCommonPrefix {
   /* Longest Common Prefix
            Easy
    Topics
    premium lock icon
            Companies
    Write a function to find the longest common prefix string amongst an array of strings.

    If there is no common prefix, return an empty string "".*/

    public static void main(String[] args) {
        String[] input = {"flower", "flow", "flight"};

        System.out.println(Arrays.stream(input).sorted(Comparator.comparingInt(String::length)).toList());
        System.out.println(longestCommonPrefix(input));
        System.out.println(longestCommonPrefixUsingStream1(input));
        System.out.println(longestCommonPrefixUsingStream2(input));


    }

    public static String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs,Comparator.comparingInt(String::length));
        System.out.println("Data: ");
        String comparator = strs[0];
        StringBuilder text = new StringBuilder();
        outerloop:
        for (int k = 0;k<comparator.length();k++){
            text.append(comparator.charAt(k));
            for(int i =1;i<strs.length;i++){
                if (strs[i].charAt(k)!=comparator.charAt(k)){
                    text.deleteCharAt(k);
                    break outerloop;
                }
            }
        }


        return text.toString();

    }

    public static String longestCommonPrefixUsingStream1(String[] strs) {
        String shortString = Arrays.stream(strs).min(Comparator.comparingInt(String::length)).orElse("");

        return IntStream
                .range(0,shortString.length())
                .takeWhile(i->Arrays
                        .stream(strs)
                        .filter(j->j.charAt(i)==shortString.charAt(i))
                        .toList()
                        .size()==strs.length)
                .mapToObj(k->String.valueOf(shortString.charAt(k)))
                .collect(Collectors.joining());
    }

    public static String longestCommonPrefixUsingStream2(String[] strs) {
        String shortString = Arrays.stream(strs).min(Comparator.comparingInt(String::length)).orElse("");

        return IntStream
                .range(0,shortString.length())
                .takeWhile(i->Arrays.stream(strs).allMatch(j->j.charAt(i)==shortString.charAt(i)))
                .mapToObj(k->String.valueOf(shortString.charAt(k)))
                .collect(Collectors.joining());
    }


//    Efficient Way
/*public String longestCommonPrefix(String[] strs) {
    if (strs == null || strs.length == 0) return "";

    String prefix = strs[0];
    for (int i = 1; i < strs.length; i++) {
        while (!strs[i].startsWith(prefix)) {
            prefix = prefix.substring(0, prefix.length() - 1);
            if (prefix.isEmpty()) return "";
        }
    }
    return prefix;
}*/




}

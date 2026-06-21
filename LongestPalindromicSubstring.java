import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LongestPalindromicSubstring {

    public static void main(String[] args) {
        System.out.println(longestPalindrome("abcbajk"));
        System.out.println(longestPalindromeUsingStream("abcbajk"));

        System.out.println(longestPalindrome("babad"));
        System.out.println(longestPalindromeUsingStream("babad"));
    }

    public static String longestPalindrome(String s) {
        String output = "";
        for(int i =0;i<s.length();i++){
            for(int j =i;j<s.length();j++){
                String s1 = s.substring(i,j+1);
                String s2 = new StringBuilder(s1).reverse().toString();
                if(s1.equals(s2)) {
                    if (output.length()<s1.length()) {
                        output = s1;
                    }
                }
            }
        }
        return output;
    }


    public static Object longestPalindromeUsingStream(String s) {
        return IntStream.range(0,s.length()).boxed()
                .flatMap(i->IntStream
                        .range(i,s.length())
                        .mapToObj(k->s.substring(i,k+1))
                        .filter(sub->sub.contentEquals(new StringBuilder(sub).reverse().toString()))
                )
                .max(Comparator.comparingInt(String::length)).orElse("");
    }

//    This format is good but this is time complexity



}

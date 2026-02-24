import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LongestPalindromicSubstring {

    public static void main(String[] args) {
        System.out.println(longestPalindrome("abcbajk"));
        System.out.println(longestPalindrome("babad"));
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

//    This format is good but this is time complexity



}

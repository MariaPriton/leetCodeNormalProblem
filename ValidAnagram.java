import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    /*Given two strings s and t, return true if t is an anagram of s, and false otherwise.*/
    public static void main(String[] args) {
        String s = "anagrama";
        String t = "nagarame";
//        System.out.println(isAnagram(s,t));
        System.out.println(isAnagramEfficient(s,t));
    }


//    Normal Way
    public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Integer> c = new HashMap<>();
        for(int i=0;i<s.length();i++){
            Character ch = s.charAt(i);
            if(c.containsKey(ch)){
                c.put(ch,c.get(ch)+1);
            }
            else{
                c.put(ch,1);
            }
        }
        for(int i=0;i<t.length();i++){
            Character ch = t.charAt(i);
            if(c.containsKey(ch) && c.get(ch)!=0){
                c.put(ch,c.get(ch)-1);
            }
            else{
                return false;
            }
        }
        return true;
    }


    public static boolean isAnagramEfficient(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26]; // assuming lowercase a-z only
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
        /*Step-by-step sample walkthrough
Sample 1: s = "listen", t = "silent"
Assumption: Both strings are lowercase a–z.

We iterate i from 0 to 5 (length 6):

i = 0

s.charAt(0) = 'l' → index = 'l' - 'a' = 11 → count[11]++ (0 → 1)

t.charAt(0) = 's' → index = 's' - 'a' = 18 → count[18]-- (0 → -1)

i = 1

s: 'i' → index 8 → count[8]++ (0 → 1)

t: 'i' → index 8 → count[8]-- (1 → 0)

i = 2

s: 's' → index 18 → count[18]++ (-1 → 0)

t: 'l' → index 11 → count[11]-- (1 → 0)

i = 3

s: 't' → index 19 → count[19]++ (0 → 1)

t: 'e' → index 4 → count[4]-- (0 → -1)

i = 4

s: 'e' → index 4 → count[4]++ (-1 → 0)

t: 'n' → index 13 → count[13]-- (0 → -1)

i = 5

s: 'n' → index 13 → count[13]++ (-1 → 0)

t: 't' → index 19 → count[19]-- (1 → 0)

After loop: All entries in count are 0.

Result: Final check passes → returns true.*/
    }
}

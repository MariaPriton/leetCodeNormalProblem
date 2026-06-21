import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FirstUniqueCharacter {


    /*387. First Unique Character in a String
Easy
Topics
premium lock icon
Companies
Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.



Example 1:

Input: s = "leetcode"

Output: 0

Explanation:




The character 'l' at index 0 is the first character that does not occur at any other index.*/



    public int firstUniqChar(String s) {
        int[] freq = new int[26]; // frequency array for lowercase letters

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Find the first character with frequency 1
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1; // no unique character


//        Efficient Way Using Stream
        /* // Step 1: Count frequency of each character
        Map<Character, Long> freqMap = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        // Step 2: Find first index with frequency == 1
        return IntStream.range(0, s.length())
                .filter(i -> freqMap.get(s.charAt(i)) == 1)
                .findFirst()
                .orElse(-1);*/
    }

    public static void main(String[] args) {
        FirstUniqueCharacter obj = new FirstUniqueCharacter();
        System.out.println(obj.firstUniqChar("leetcode"));     // 0
        System.out.println(obj.firstUniqChar("loveleetcode")); // 2
        System.out.println(obj.firstUniqChar("aabb"));


    }
}

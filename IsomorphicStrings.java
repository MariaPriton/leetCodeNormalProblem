import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {
    /*Given two strings s and t, determine if they are isomorphic.

Two strings s and t are isomorphic if the characters in s can be replaced to get t.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.



🔑 Key Idea
Two strings are isomorphic if you can transform one into the other by consistently replacing each character with another character.

Consistency rule: Every occurrence of a character in the first string must always map to the same character in the second string.

Uniqueness rule: No two different characters in the first string can map to the same character in the second string.

Self-mapping allowed: A character can map to itself.

📝 Step-by-Step Explanation
Check lengths

If s and t have different lengths, they can’t be isomorphic. Example: s = "ab", t = "abc" → ❌ not isomorphic.

Create a mapping

Imagine a dictionary (or table) where you record how each character in s maps to a character in t.

At the same time, you need a reverse mapping to ensure uniqueness (no two characters in s map to the same character in t).

Walk through characters one by one

For each position i, look at s[i] and t[i].

If s[i] has not been mapped yet, assign it to t[i].

If it has been mapped, check if the mapping is consistent.

Also check that t[i] is not already mapped from another character.

✅ Examples
Example 1
s = "egg", t = "add"

e → a

g → d

Both mappings are consistent and unique. ✔️ Isomorphic.

Example 2
s = "foo", t = "bar"

f → b

o → a (but later o would need to map to r) → conflict! ❌ Not isomorphic.

Example 3
s = "paper", t = "title"

p → t

a → i

p → t (consistent)

e → l

r → e ✔️ Isomorphic.

Example 4
s = "ab", t = "aa"

a → a

b → a (but a is already mapped from a) → violates uniqueness rule. ❌ Not isomorphic.
    */

    public static void main(String[] args) {

        System.out.println(isIsomorphic("bcbc","baba"));
    }


//    Way 1 this one is not workoutable for this
//            System.out.println(isIsomorphic("badc","bab"));

    public static boolean isIsomorphic(String s, String t) {
        Map<Character,Character> characterMap = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i =0;i<s.length();i++){
            if(characterMap.containsKey(s.charAt(i)) && t.charAt(i)!=characterMap.get(s.charAt(i))) {
                return false;
            }

            else{
                characterMap.put(s.charAt(i),t.charAt(i));
            }

        }
        return true;
    }



// Way 2

//    public static boolean isIsomorphic(String s, String t) {
//        if(s.length()!=t.length()){
//            return false;
//        }
//        Map<Character,Character> characterMap = new HashMap<>();
//        for(int i=0;i<s.length();i++){
//            Character sch = s.charAt(i);
//            Character tch = t.charAt(i);
//            if(!characterMap.containsKey(sch)){
//                characterMap.put(sch,tch);
//            }
//            if(!characterMap.containsKey(tch)){
//                characterMap.put(tch,sch);
//            }
//
//        }
//
//        for(int j=0;j<s.length();j++){
//            Character sch = s.charAt(j);
//            Character tch = t.charAt(j);
//            if(characterMap.get(sch)!=tch || characterMap.get(tch)!=sch){
//                return false;
//            }
//        }
//        return true;
//    }

}

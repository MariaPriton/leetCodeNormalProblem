import java.util.*;

public class ValidParenthesis {






//    Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
//
//    An input string is valid if:
//
//    Open brackets must be closed by the same type of brackets.
//    Open brackets must be closed in the correct order.
//    Every close bracket has a corresponding open bracket of the same type.
//
//
//    Example 1:
//
//    Input: s = "()"
//
//    Output: true
//
//    Example 2:
//
//    Input: s = "()[]{}"
//
//    Output: true
//
//    Example 3:
//
//    Input: s = "(]"
//
//    Output: false
//
//    Example 4:
//
//    Input: s = "([])"
//
//    Output: true
//
//    Example 5:
//
//    Input: s = "([)]"
//
//    Output: false

    public static void main(String[] args) {
        Boolean ststus =isValid("()");
        System.out.println(ststus);

        List<Integer> list = List.of(2,9,4);
        list.stream().sorted();
        System.out.println(list.stream().max(Integer::compare));

    }

    public static boolean isValid(String s) {
        if (s.length()%2==1) return Boolean.FALSE;
        Map<Character,Character> charData = Map.of(
                '(',')',
                '[',']',
                '{','}'
        );
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i<s.length();i++) {
            Character c = s.charAt(i);
            if (c=='(' || c=='{' || c=='['){
                stack.push(c);
            }
            else {

                if (stack.empty()){
                    return Boolean.FALSE;
                }
                else{
                    if (charData.get(stack.pop())!=c){
                        return Boolean.FALSE;
                    }
                }
            }
        }
        if (stack.empty()){
            return Boolean.TRUE;

        }
        else {
            return Boolean.FALSE;
        }

    }
}

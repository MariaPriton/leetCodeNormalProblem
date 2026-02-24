import java.util.HashMap;
import java.util.Map;

public class RomanToNumeric {

//    Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.
//
//            Symbol       Value
//    I             1
//    V             5
//    X             10
//    L             50
//    C             100
//    D             500
//    M             1000
//    For example, 2 is written as II in Roman numeral, just two ones added together. 12 is written as XII, which is simply X + II. The number 27 is written as XXVII, which is XX + V + II.

    public static void main(String[] args) {
        Integer romanToInt =romanToInt("LC");
        System.out.println(romanToInt);

    }

    public static int romanToInt(String s) {
        /*Map<Character,Integer> dataSet = new HashMap<>();

        dataSet.put('I',1);
        dataSet.put('V',5);
        dataSet.put('X',10);
        dataSet.put('L',50);
        dataSet.put('C',100);
        dataSet.put('D',500);
        dataSet.put('M',1000);
        Integer value = 0;
        for(int i =0;i<s.length();i++){
            System.out.println(s.charAt(i));
            if(s.charAt(i)=='I'&& i+1<s.length() && s.charAt(i+1)=='V'){
                value+=4;
                i++;
            } else if (s.charAt(i)=='I'&& i+1<s.length() && s.charAt(i+1)=='X') {
                value+=9;
                i++;
            }
            else if(s.charAt(i)=='X'&& i+1<s.length() && s.charAt(i+1)=='L'){
                value+=40;
                i++;
            } else if (s.charAt(i)=='X'&& i+1<s.length() && s.charAt(i+1)=='C') {
                value+=90;
                i++;
            }
            else if(s.charAt(i)=='C'&& i+1<s.length() && s.charAt(i+1)=='D'){
                value+=400;
                i++;
            } else if (s.charAt(i)=='C'&& i+1<s.length() && s.charAt(i+1)=='M') {
                value+=900;
                i++;
            }
            else{
                value+=Integer.valueOf(dataSet.get(s.charAt(i)).toString());
            }

        }
        return value;*/


//        Efficient Code
        Map<Character, Integer> romanMap = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );

        int total = 0;
        int prevValue = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            int currentValue = romanMap.get(s.charAt(i));
            if (currentValue < prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }
            prevValue = currentValue;
        }

        return total;

    }


}

import java.util.*;

public class PracticeProgram {

    public static void main(String[] args) {

        int[] in = {9};
        plusOne(in);


        String[] stIn = {"This", "is", "an", "example", "of", "text", "justification."};
        fullJustify(stIn,16);

        int[] in2 = {0,9};
        largestRectangleArea(in2);


        System.out.println(fact(9));
        System.out.println(checkAnagram());
        findMissingNumber();



    }
    public static int[] plusOne(int[] digits) {
        /*Integer data = Integer.valueOf(Arrays.stream(digits).mapToObj(i->String.valueOf(i)).collect(Collectors.joining()));
        data++;
        String[] result = data.toString().split("");

        return Arrays.stream(result).mapToInt(i->Integer.valueOf(i)).toArray();*/
        int[] out = new int[digits.length];
        int index = digits.length;
        int remainder=1;
        while (index!=0){
            index--;
            int value = digits[index]+remainder;
            if(value>9){
                out[index]=0;
                remainder=1;
            }
            else{
                remainder=0;
                out[index]=value;
            }
        }

        if (remainder==0){
            return out;
        }
        else {
            int[] outData = new int[out.length+1];
            for(int i =out.length-1;i>=0;i--){
                outData[i+1]=out[i];
            }
            outData[0]=1;
            return outData;
        }


    }


    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> out = new ArrayList<>();
        StringBuilder st = new StringBuilder();
        for (int i=0;i<words.length;i++){

            if((st.toString().length()+words[i].length())<=maxWidth){
                st.append(words[i]);
                st.append(" ");
            }
            else {
                out.add(st.toString());
                st=new StringBuilder();
                st.append(words[i]);
                if(i==words.length-1){
                    out.add(st.toString());
                }
            }
        }
        return out;

    }



    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int h = (i == n ? 0 : heights[i]);
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }


    public  static String getReversedString(String input){
        List<String> str = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<input.length();i++){
            Character ch = input.charAt(i);
            if(ch==' ' ){
                str.add(sb.toString());
                sb = new StringBuilder();
            } else if (i==input.length()-1) {
                sb.append(ch);
                str.add(sb.toString());
            } else{
                sb.append(ch);
            }

        }
        StringBuilder out = new StringBuilder();
        for(String i : str){
            out.append(new StringBuffer(i).reverse());
            out.append(' ');
        }
        return out.toString();
    }



    public static int fact(int n) {
        if(n==0) return 1;
        return n * fact(n-1);
    }



    public static String checkAnagram() {
        String s1 = "listen", s2 = "silent";
        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        return Arrays.equals(a1,a2) ? "Anagram" : "Not Anagram";
    }


    public static void findMissingNumber() {
        int[] arr = {1,2,4,5};
        int n = 5;
        int sum = n*(n+1)/2;
        int arrSum = 0;
        for(int num: arr) arrSum += num;
        System.out.println("Missing number: " + (sum - arrSum));
    }


    Map<Character,Character> map = Map.of(
            '{','}',
            '[',']',
            '(',')'
    );



}

public class LengthofLastWord {
    public static void main(String[] args) {


    }


    public int lengthOfLastWord(String s) {
        String[] strings = s.trim().split(" ");
        return strings[strings.length-1].length();
    }

//    Efficient Code
//public int lengthOfLastWord(String s) {
//    int length = 0;
//    int i = s.length() - 1;
//
//    // Skip trailing spaces
//    while (i >= 0 && s.charAt(i) == ' ') {
//        i--;
//    }
//
//    // Count characters of the last word
//    while (i >= 0 && s.charAt(i) != ' ') {
//        length++;
//        i--;
//    }
//
//    return length;
//}

}

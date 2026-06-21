import java.util.stream.IntStream;

public class FirstOccurrenceinString {
    public static void main(String[] args) {
        Integer romanToInt =strStr("PRITON","TON");
//        Integer romanToInt =strStr("mississippi","issip");
        System.out.println(romanToInt);
        System.out.println(strStrUsingStream("PRITON","TON"));

    }

    public static int strStr(String haystack, String needle) {
        if(needle.length() > haystack.length()){
            return -1;
        }
        int k=-1;
        for(int i=0;i<haystack.length();i++){
            k=i;
            for(int j=0;j<needle.length();j++){
                if(haystack.length()>=(i+needle.length())){
                    char ch = haystack.charAt(i+j);
                    char ne = needle.charAt(j);
                    if(ch==ne){
                        if(j==(needle.length()-1)){
                            return k;
                        }
                    }
                    else{
                        k=-1;
                        break;
                    }
                }
                else{
                    return -1;
                }

            }

        }
        return k;
    }

    public static int strStrUsingStream(String haystack, String needle) {
        return IntStream
                .range(0,haystack.length()-needle.length()+1)
                .filter(i->haystack.substring(i,i+needle.length()).equals(needle))
                .findFirst()
                .orElse(-1);
    }


//    Efficient Code
//public static int strStr(String haystack, String needle) {
//    if (needle.isEmpty()) return 0; // edge case
//    if (needle.length() > haystack.length()) return -1;
//
//    for (int i = 0; i <= haystack.length() - needle.length(); i++) {
//        if (haystack.substring(i, i + needle.length()).equals(needle)) {
//            return i;
//        }
//    }
//    return -1;
//}
}

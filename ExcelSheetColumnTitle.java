import java.util.Map;

public class ExcelSheetColumnTitle { //INCOMPLETE
    public static void main(String[] args) {
       System.out.println(convertToTitle(708));
//        System.out.println(convertToTitle(1));
//        System.out.println(convertToTitle(2147483647));



    }


    public static String convertToTitle(int columnNumber) {
        Map<Integer, String> data = Map.ofEntries(
                Map.entry(1, "A"),                Map.entry(2, "B"),               Map.entry(3, "C"),                Map.entry(4, "D"),                Map.entry(5, "E"),                Map.entry(6, "F"),                Map.entry(7, "G"),                Map.entry(8, "H"),                Map.entry(9, "I"),                Map.entry(10, "J"),                Map.entry(11, "K"),                Map.entry(12, "L"),                Map.entry(13, "M"),                Map.entry(14, "N"),                Map.entry(15, "O"),                Map.entry(16, "P"),                Map.entry(17, "Q"),
                Map.entry(18, "R"),                Map.entry(19, "S"),                Map.entry(20, "T"),
                Map.entry(21, "U"),                Map.entry(22, "V"),
                Map.entry(23, "W"),                Map.entry(24, "X"),
                Map.entry(25, "Y"),                Map.entry(26, "Z")
        );


        StringBuilder s = new StringBuilder();
        if(columnNumber<=26){
            return data.get(columnNumber);
        }
        else{
            int re = columnNumber%26;
            int value = (columnNumber-re)/26;
            if(value>26){
                s.append(convertToTitle(value));
                s.append(data.get(re));
            }
            else{
                return data.get(re);
            }
        }
        return s.toString();
    }
}

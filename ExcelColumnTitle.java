public class ExcelColumnTitle {

    public static String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--; // adjust for 1-indexing
            int remainder = columnNumber % 26;
            char letter = (char) ('A' + remainder);
            result.insert(0, letter); // prepend character
            columnNumber /= 26;
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(10%8);
        System.out.println(27%26);
        System.out.println(convertToTitle(27));   // A
        System.out.println(convertToTitle(29));
        System.out.println(convertToTitle(28));
        System.out.println(convertToTitle(1));   // A
        System.out.println(convertToTitle(28));  // AB
        System.out.println(convertToTitle(701)); // ZY
        System.out.println(convertToTitle(705)); // AAC
        System.out.println(convertToTitle(701)); // ZY

    }
}

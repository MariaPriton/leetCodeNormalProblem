public class ExcelColumnNumber {
    public static int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            char c = columnTitle.charAt(i);
            int value = c - 'A' + 1; // 'A' -> 1, 'B' -> 2, ..., 'Z' -> 26
            result = result * 26 + value;
        }
        return result;
    }

    public static int titleToNumberUsingStream(String columnTitle) {
        return columnTitle.chars()                       // IntStream of char codes
                .map(c -> c - 'A' + 1)                   // convert 'A'→1, 'B'→2, ..., 'Z'→26
                .reduce(0, (result, value) -> result * 26 + value);
    }

    public static void main(String[] args) {
        System.out.println(titleToNumber("A"));   // 1
        System.out.println(titleToNumber("B"));   // 2
        System.out.println(titleToNumber("Z"));   // 26
        System.out.println(titleToNumber("AA"));  // 27
        System.out.println(titleToNumber("AB"));  // 28
        System.out.println(titleToNumber("ZY"));  // 701
        System.out.println(titleToNumber("AAC")); // 705
        System.out.println(titleToNumberUsingStream("AAC"));
    }
}

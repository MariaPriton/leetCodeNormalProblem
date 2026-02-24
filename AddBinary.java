public class AddBinary {
    public static void main(String[] args) {
        System.out.println(addBinary("11","1"));

    }
    public static String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry != 0) {
            int digitA = (i >= 0) ? a.charAt(i) - '0' : 0;
            int digitB = (j >= 0) ? b.charAt(j) - '0' : 0;

            int sum = digitA + digitB + carry;
            sb.append(sum % 2);   // current bit
            carry = sum / 2;      // update carry

            i--;
            j--;
        }

        return sb.reverse().toString();
    }




   /* 🔍 Example Walkthrough
    Input: a = "1010" b = "1011"

    Steps:

            0+1 = 1 → append 1, carry=0

            1+1 = 2 → append 0, carry=1

            0+0+1 = 1 → append 1, carry=0

            1+1 = 2 → append 0, carry=1

    carry=1 → append 1

    Result (before reverse): "10101" Final Output: "10101"*/
}

public class ValidPalindrom {
    public static void main(String[] args) {
        int[] i={7,1,5,3,6,4};
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
    }

    public static boolean isPalindrome(String s) {
        String filtered = s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        StringBuilder stringBuilder = new StringBuilder();
        for(int i=filtered.length()-1;i>=0;i--){
            stringBuilder.append(filtered.charAt(i));
        }
        return filtered.equals(stringBuilder.toString());
    }
}

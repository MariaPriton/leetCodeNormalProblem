public class StringtoIntegeratoi {
    public static void main(String[] args) {
        System.out.println(myAtoi("words and 987"));
    }
    public static int myAtoi(String s) {
        Boolean minus = false;
        String cleaned = s.trim().replaceAll("\\s+", "");
        StringBuilder finalStr = new StringBuilder();
        for(int i = 0;i<cleaned.length();i++){
            Character cha = cleaned.charAt(i);
            if(cha=='-'){
                if(!finalStr.toString().equalsIgnoreCase("")){
                    break;
                }
                else{
                    minus = true;
                    finalStr=new StringBuilder();
                }
            }
            else {
                if(cha.toString().matches("[0-9]")){
                    finalStr.append(cha);
                }
                else if (!finalStr.toString().equalsIgnoreCase("")){
                    break;
                }
                else{
                    finalStr.append('0');
                    break;
                }
            }
        }
        return minus == true?Integer.valueOf(finalStr.toString())*-1:Integer.valueOf(finalStr.toString());
    }
}

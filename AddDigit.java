public class AddDigit {
    /*Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.*/

    public static void main(String[] args) {
        System.out.println(addDigits(38));
    }

    public static int addDigits(int num) {
        int sum=0;
        while (num!=0){
            sum=sum+num%10;
            num=num/10;
        }
        if(sum<10){
            return sum;
        }
        else{
            return addDigits(sum);
        }
    }
}

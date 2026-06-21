import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class CoinExchangeGreedy {

    private static final int[] coins = {2000,500,200,100,50,20,10,5,2,1};
    public static void main(String[] args) {
        getCoinExchangeStatment(13948);
        System.out.println(getCoinExchangeStatmentUsingStream(13948));
    }

    public static Map<String,Integer> getCoinExchangeStatment(Integer amount){
        Map<String,Integer> result = new HashMap<>();
        for(Integer i : coins){
            if(amount>=i){
                int count = amount/i;
                amount = amount%i;
                result.put("Amount Rs."+i,count);
                System.out.println("Amount Rs."+i+" * "+count+" = Rs."+(i*count)+"/-");
            }
        }
        return result;
    }

    public  static Map<String,Integer> getCoinExchangeStatmentUsingStream(Integer amount){
        AtomicInteger balanceAmount = new AtomicInteger(amount);
        return Arrays.stream(coins).boxed().sorted(Comparator.reverseOrder()).map(i->{
            int count = balanceAmount.get()/i;
            balanceAmount.set(balanceAmount.get()%i);
            return Map.entry("Amount Rs." + i, count);
        }).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
    }
}

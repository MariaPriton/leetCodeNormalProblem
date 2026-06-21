import java.util.stream.IntStream;

public class BestTimeBuyandSelStock {
    public static void main(String[] args) {
        int[] i={7,1,5,3,6,4};
        System.out.println(maxProfit(i));
        System.out.println("Using Stream : "+maxProfitUsingStream(i));
    }
    public static int maxProfit(int[] prices) {
        int maxProfit=0;
        for (int i = 0;i<prices.length;i++){
            for (int j=i+1;j<prices.length;j++){
                int profit = prices[j]-prices[i];
                if(profit>maxProfit){
                    maxProfit=profit;
                }
            }
        }
        return maxProfit;
    }

    public static int maxProfitUsingStream(int[] prices) {
        return IntStream.range(0,prices.length-1)
                .flatMap(
                        i->IntStream.range(i,prices.length-1)
                                .map(j->prices[j]-prices[i])
                ).max().orElse(0);
    }

}

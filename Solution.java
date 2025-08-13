public class Solution {
    public static int maxProfit(int[] prices) {
        int min=0;
        for(int i=0;i<prices.length;i++)
        {
            if(prices[i]<prices[min])
            {
                min=i;
            }
        }
        if(min==prices.length-1)
        {
            return 0;
        }
        else
        {
            int max=min;
            for(int j=min;j<prices.length;j++)
            {
                if(prices[j]>prices[max])
                {
                    max=j;
                }
            }
            return prices[max]-prices[min];
        }
    }
    public static void main(String[] args)
    {
        int[] num={7,1,4,5,6,2};
        System.out.println(maxProfit(num));
    }
}
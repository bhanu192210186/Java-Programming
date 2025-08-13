import java.util.Scanner;

public class MaxProfit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of days:");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        System.out.println(ans(a));
    }
    public static int ans(int[] arr)
    {
        int max_profit=0;
        int minPrice=Integer.MAX_VALUE;
        for(int price:arr)
        {
            if(price<minPrice)
            {
                minPrice=price;
            }
            else {
                max_profit=Math.max(max_profit,price-minPrice);
            }
        }
       return max_profit;
    }
}

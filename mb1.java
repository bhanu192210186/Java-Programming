import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class mb1 {
    public static int sockMerchant(int n, int[] ar) {
        // Write your code here
        boolean b[]=new boolean[ar.length];
        int result=0;
        for(int i=0;i<n-1;i++)
        {
            int count=0;
            for(int j=i+1;j<n;j++)
            {
                if(ar[i]==ar[j] && !b[j])
                {
                    count++;
                    b[j]=true;
                }
            }
            if(count%2==0 && !b[i])
            {
                result++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        System.out.println(sockMerchant(n,a));
    }
}

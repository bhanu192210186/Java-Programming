import java.util.Scanner;

public class FindUniqueInOddNumEle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int res=0;
        for(int i=0;i<32;i++)
        {
            int bitSum=0;
            for(int nums:a)
            {
                if(((nums>>i)&1)==1)
                {
                    bitSum++;
                }
            }
            if(bitSum%3==1)
            {
                res|=1<<i;
            }
        }
        System.out.println(res);
    }
}

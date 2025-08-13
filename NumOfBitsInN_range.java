import java.util.Arrays;
public class NumOfBitsInN_range {
    public static void main(String[] args) {
        int n=2;
        int[] a=new int[n+1];
        for(int i=1;i<=n;i++)
        {
            int c=0;
            int x=i;
            while(x!=0)
            {
                if((x&1)==1)
                {
                    c++;
                }
                x=x>>1;
            }
            a[i]=c;
        }
        System.out.println(Arrays.toString(a));
        for (int i = 0; i < a.length; i++) {
            System.out.println(isPrime(a[i]));
        }
    }
    public static boolean isPrime(int n)
    {
        for(int i=2;i<Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
                return false;
            }
        }
        return true;
    }
}
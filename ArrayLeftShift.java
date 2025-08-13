import java.util.Scanner;
import java.util.Arrays;
public class ArrayLeftShift
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        for(int i=0;i<n-1;i++)
        {
            if(i==0)
            {
                a[n-1]=a[0];
                a[i]=a[i+1];
            }
            else
            {
                a[i]=a[i+1];
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
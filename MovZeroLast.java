import java.util.Scanner;

public class MovZeroLast {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int[] b=new int[n];
        for(int i=n;i>1;i--)
        {
            System.out.print(a[i]);
        }
    }
}

import java.util.Arrays;
import java.util.Scanner;

public class RightRotate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter the elements in array:");
        for(int i=0;i<n;a[i++]=sc.nextInt());
        System.out.println("Enter the number of rotations");
        int m=sc.nextInt();
        for(int i=0;i<m;i++)
        {
            Result(a);
        }
        System.out.println(Arrays.toString(a));
    }
    public static void Result(int[] a)
    {
        int n=a.length;
        int  temp=a[n-1];
        for (int i = n-1; i > 0; i--) {
            a[i]=a[i-1];
        }
        a[0]=temp;
    }
}

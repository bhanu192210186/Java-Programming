import javax.xml.transform.Result;
import java.util.Arrays;
import java.util.Scanner;

public class DoubleLeftRot {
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
    public static  void Result(int[] a)
    {
        int n=a.length;
        int temp=a[0];
        for(int i=0;i<n-1;i++)
        {
            a[i]=a[i+1];
        }
        a[n-1]=temp;
    }
}

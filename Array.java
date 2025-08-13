import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int max=a[0];
        for(int i=0;i<n;i++)
        {
            if(max<a[i])
            {
                max=a[i];
            }
        }
        int max2=a[0];
        if(max==max2)
        {
            max2=a[1];
        }
        for(int i=0;i<n;i++)
        {
            if(a[i]>max2 && a[i]!=max)
            {
                max2=a[i];
            }
        }
        System.out.println(max2);
    }
}

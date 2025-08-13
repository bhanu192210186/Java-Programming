import java.util.Scanner;

public class MaxArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int max=a[0];
        for (int i = 0; i < n; i++) {
            if(max<a[i])
            {
                max=a[i];
            }
        }
        System.out.println("Maximum element is:"+max);
    }
}

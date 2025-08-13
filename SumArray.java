import java.util.Scanner;

public class SumArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of size");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int sum=0;
        for (int i = 0; i < n; i++) {
            sum=sum+a[i];
        }
        System.out.println("Sum of the array is:"+sum);
    }
}

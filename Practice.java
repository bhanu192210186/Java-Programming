import java.util.HashSet;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elments in array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        HashSet<Integer> hs=new HashSet<>();
        for (int i = 0; i < n; i++) {
            hs.add(a[i]);
        }
        System.out.println(hs.size());
    }
}
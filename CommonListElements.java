import java.util.HashSet;
import java.util.Scanner;

public class CommonListElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of students in batch1:");
        int m=sc.nextInt();
        System.out.println("Enter the number of students in batch2:");
        int n=sc.nextInt();
        String[] a=new String[m];
        String[] b=new String[n];
        for(int i=0;i<m;i++)
        {
            a[i]=sc.next();
        }
        for(int i=0;i<n;i++)
        {
            b[i]=sc.next();
        }
        HashSet<String> hs1=new HashSet<>();
        for(int i=0;i<m;i++)
        {
            hs1.add(a[i]);
        }
        HashSet<String> hs2=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            hs2.add(b[i]);
        }
        hs1.retainAll(hs2);
        System.out.println(hs1);
    }
}

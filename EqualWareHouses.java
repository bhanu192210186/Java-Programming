import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EqualWareHouses {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        if(m!=n)
        {
            System.out.println("Not equal");
        }
        int[] a=new int[m];
        int[] b=new int[n];
        for(int i=0;i<m;a[i++]=sc.nextInt());
        for(int j=0;j<n;b[j++]=sc.nextInt());
        Map<Integer,Integer>count=new HashMap<>();
        for(int item:a) count.put(item,count.getOrDefault(item,0)+1);
        for(int item:b) count.put(item,count.getOrDefault(item,0)-1);
        for(int z: count.values())
        {
            if(z!=0)
            {
                System.out.println("Inventory mismatch found");
                return;
            }
        }
        System.out.println("Inventory match");
    }
    public static int sum(int[] a)
    {
        int s=0;
        for(int i=0;i<a.length;i++)
        {
            s+=a[i];
        }
        return s;
    }
}

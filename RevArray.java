import java.util.*;

public class RevArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int start=0;
        int end=n-1;
        while(start<end)
        {
            int t=a[start];
            a[start]=a[end];
            a[end]=t;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(a));
    }
}

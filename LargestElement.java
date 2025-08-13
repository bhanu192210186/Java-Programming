import java.util.Scanner;

public class LargestElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int p_count=0,n_count=0,z_count=0,e_count=0,o_count=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]>0)
            {
                if(a[i]%2==0)
                {
                    e_count++;
                }
                else {
                    o_count++;
                }
               p_count++;
            }
            else if(a[i]<0)
            {
                if(a[i]%2==0)
                {
                    e_count++;
                }
                else {
                    o_count++;
                }
                n_count++;
            }
            else {
                z_count++;
                e_count++;
            }
        }
        System.out.println("Positive count is "+p_count+", Negative count is "+n_count+", Zero count is "+z_count+", Even number count is "+e_count+", Odd number count is "+o_count);
    }
}

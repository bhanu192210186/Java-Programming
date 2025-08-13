import java.util.Scanner;
public class CommonEleThreeArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] a=new int[m];
        int[] b=new int[n];
        int[] c=new int[k];
        for(int i=0;i<m;a[i++]=sc.nextInt());
        for(int j = 0; j <n; b[j++]=sc.nextInt());
        for(int z = 0; z <k; c[z++]=sc.nextInt());
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                for(int z=0;z<k;z++)
                {
                    if(a[i]==b[j] && b[j]==c[z])
                    {
                        System.out.println(a[i]);
                    }
                }
            }
        }
    }
}

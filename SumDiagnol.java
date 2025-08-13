import java.util.Scanner;

public class SumDiagnol {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] a=new int[m][n];
        int s1=0;
        int s2=0;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++)
        {
            s1+=a[i][i];
            s2+=a[i][n-i-1];
        }
        System.out.println(s1+" "+s2);
    }
}

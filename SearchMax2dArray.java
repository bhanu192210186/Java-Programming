import java.util.Scanner;

public class SearchMax2dArray {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int m=in.nextInt();
        System.out.println("enter the number of columns");
        int n=in.nextInt();
        int[][] arr=new int[m][n];
        System.out.println("Enter the numbers in array:");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[i][j]=in.nextInt();
            }
        }
        int ans=minSearch(arr);
        System.out.println(ans);
    }
    static int minSearch(int[][] arr)
    {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(max<arr[i][j])
                {
                    max=arr[i][j];
                }
            }
        }
        return max;
    }
}

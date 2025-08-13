import java.util.Arrays;
import java.util.Scanner;

public class Search_2dArray {
    public static void main(String[] args) {
        System.out.println("enter the number of rows:");
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[][] arr=new int[n][n];
        System.out.println("Enter the elements in array:");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[i][j]=in.nextInt();
            }
        }
        System.out.println("enter the target element:");
        int target=in.nextInt();
        int[] ans=search(arr,n,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] arr,int n,int target)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(target==arr[i][j])
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}

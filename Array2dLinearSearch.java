import java.util.Arrays;
import java.util.Scanner;

public class Array2dLinearSearch {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int m=in.nextInt();
        System.out.println("Enter the number of columns:");
        int n=in.nextInt();
        int[][] arr=new int[m][n];
        System.out.println("Enter the elements in array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j]=in.nextInt();
            }
        }
        System.out.println("Enter the target element:");
        int target=in.nextInt();
        System.out.println(Arrays.toString(search(arr,target)));
    }
    static int[] search(int[][] arr,int target)
    {
        for (int i = 0; i <arr.length ; i++) {
            {
                for (int j = 0; j <arr[i].length ; j++)
                {
                    if(arr[i][j]==target)
                    {
                        return new int[] {i,j};
                    }
                }
            }
        }
        return new int[] {-1,-1};
    }
}

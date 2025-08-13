import java.util.Scanner;
import java.util.Arrays;
public class RowColWiseSortSearch {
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
        int rows=0;
        int col= arr.length-1;
        while(rows<arr.length && col>0)
        {
            if(arr[rows][col]==target)
            {
                return new int[] {rows,col};
            }
            else if(arr[rows][col]>target)
            {
                col--;
            }
            else
            {
                rows++;
            }
        }
        return new int[] {-1,-1};
    }
}

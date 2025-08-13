import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter the number of elements:");
        int n=in.nextInt();
        System.out.println("Enter the numbers:");
        int[] arr=new int[n];
        boolean swapped=true;
        for (int i = 0; i < n ; i++) {
            arr[i]=in.nextInt();
        }
        for(int i=0;i<n-1;i++)
        {
            swapped=false;
            for (int j =1; j <n-i-1; j++) {
                if(arr[j]<arr[j-1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    swapped=true;
                }
            }
            if(!swapped)
            {
                break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}

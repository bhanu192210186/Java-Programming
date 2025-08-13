import java.util.Scanner;

public class Min_Array {
    public static void main(String[] args) {
        System.out.println("Enter the number of elements in array:");
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println("Enter the numbers in array");
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
           arr[i]=in.nextInt();
        }
        int ans=min(arr);
        System.out.println(ans);
    }
    static int min(int[] arr)
    {
        if(arr.length<=0)
        {
            return -1;
        }
        int min=arr[0];
        for(int i=1;i< arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        return min;
    }
}

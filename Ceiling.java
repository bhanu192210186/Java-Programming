import java.util.Scanner;

public class Ceiling {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number of elements in array:");
        int n=in.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the numbers in array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }
        System.out.println("Enter the target element:");
        int target=in.nextInt();
        int ans=ceil(arr,target);
        System.out.println(ans);
    }
    static int ceil(int[] arr,int target)
    {
        if(target>arr[arr.length-1])
        {
            return 0;
        }
        int start=0,end= arr.length-1;
        while(start<=end)
        {
           int mid=start+(end-start)/2;
            if(target==arr[mid])
            {
                return arr[mid];
            }
            else if(arr[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return arr[start];
    }
}

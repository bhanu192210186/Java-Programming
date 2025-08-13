import java.util.Scanner;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number of  elements in array:");
        int n=in.nextInt();
        System.out.println("Enter the elements in array:");
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }
        System.out.println("Enter the target element:");
        int target=in.nextInt();
        int ans=binarySearch(arr,target);
        System.out.println(ans);
    }
    static int binarySearch(int[] arr,int target)
    {
        int start=0;
        int end= arr.length-1;
        int mid=0;
        while(start<=end)
        {
            mid=start+(end-start)/2;
            if(target==arr[mid])
            {
                return mid;
            }
            if(arr[start]<arr[end])
            {
                if(arr[mid]>target)
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
            else
            {
                if(arr[mid]<target)
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
        }
        return -1;
    }
}

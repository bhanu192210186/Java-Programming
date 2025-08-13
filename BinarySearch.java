import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number of elements in array:");
        int n=in.nextInt();
        System.out.println("Enter the numbers in elements:");
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
         arr[i]=in.nextInt();
        }
        System.out.println("Enter the element to search:");
        int target=in.nextInt();
        int ans=search(arr,target);
        System.out.println(ans);
    }
    static int search(int[] arr,int target)
    {
        int  start=0;
        int end=arr.length-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]==target)
            {
                return mid;
            }
            else if(arr[mid]>target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return -1;
    }
}

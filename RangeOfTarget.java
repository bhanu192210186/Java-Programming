import java.util.Arrays;
import java.util.Scanner;

public class RangeOfTarget {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=in.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements in array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }
        System.out.println("enter the target element:");
        int target=in.nextInt();
        int[] ans=searchRange(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] searchRange(int[] arr,int target)
    {
        int[] ans={-1,-1};
        ans[0]=search(arr,target,true);
        if(ans[0]!=-1)
        ans[1]=search(arr,target,false);
        return ans;
    }
    static int search(int[] arr,int target,boolean first)
    {
        int ans=-1;
        int start=0;
        int end= arr.length-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(target<arr[mid])
            {
                end=mid-1;
            }
            else if(target>arr[mid])
            {
                start=mid+1;
            }
            else
            {
                ans=mid;
                {
                    if(first)
                    {
                        end=mid-1;
                    }
                    else
                    {
                        start=mid+1;
                    }
                }
            }
        }
        return ans;
    }
}

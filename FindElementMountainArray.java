public class FindElementMountainArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,3,1};
        int target=3;
        System.out.println(peak(arr));
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr,int target)
    {
        int p=peak(arr);
        int f=orderBS(arr,target,0,p);
        if(f!=-1)
        {
            return f;
        }
        int e=orderBS(arr,target,p+1,arr.length-1);
        return e;
    }
    static int peak(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1])
            {
                end=mid;
            }
            else
            {
                start=mid+1;
            }
        }
        return start;
    }
    static int orderBS(int[] arr,int target,int start,int end)
    {
        if(arr[0]<arr[arr.length-1])
        {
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
                    return mid;
                }
            }
        }
        else
        {
            while(start<=end)
            {
                int mid=start+(end-start)/2;
                if(target>arr[mid])
                {
                    end=mid-1;
                }
                else if(target<arr[mid])
                {
                    start=mid+1;
                }
                else
                {
                    return mid;
                }
            }
        }
        return -1;
    }
}

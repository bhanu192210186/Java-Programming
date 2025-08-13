public class RotatedArraySearch {
    public static void main(String[] args) {
        int[] a={3,4,5,6,1,2};
        int target=1;
        System.out.println(pivot(a));
        System.out.println(rotatedSearch(a,target));
    }
    static int rotatedSearch(int[] arr,int target)
    {
        int p=pivot(arr);
        if(p==-1)
        {
            return BS(arr,target,0, arr.length-1);
        }
        if(arr[p]==target)
        {
            return p;
        }
        if(target>=arr[0])
        {
            return BS(arr,target,0,p-1);
        }
        return BS(arr,target,p+1, arr.length-1);
    }
    static int pivot(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        int mid=0;
        while(start<=end)
        {
             mid=start+(end-start)/2;
            if(mid<end && arr[mid]>arr[mid+1])
            {
                return mid;
            }
            else if(mid>start && arr[mid]<=arr[mid-1])
            {
                return mid-1;
            }
            else if(arr[start]>arr[mid])
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return -1;
    }
    static int BS(int[] arr,int target,int start,int end)
    {
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]==target)
            {
                return mid;
            } else if(target<arr[mid])
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return -1;
    }
}

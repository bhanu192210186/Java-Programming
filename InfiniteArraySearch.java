public class InfiniteArraySearch {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10,12,14,16,18,20};
        int target=16;
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr,int target)
    {
        int start=0;
        int end=1;
        while(target>arr[end])
        {
            int t=end+1;
            end=end+(end-start+1);
            start=t;

        }
        int ans=search(arr,target,start,end);
        return ans;
    }
    static int search(int[] arr,int target,int start,int end)
    {
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(target<arr[mid])
            {
                end=mid-1;
            } else if (target>arr[mid])
            {
                start=mid+1;
            }
            else
            {
                return mid;
            }
        }
        return -1;
    }
}

public class MergeSort {
    public static void conquere(int[] arr,int s,int mid,int e)
    {
        int[] arr2=new int[e-s+1];
        int index1=s;
        int index2=mid+1;
        int a=0;
        while(index1<=mid && index2<=e)
        {
            if(arr[index1]<=arr[index2])
            {
                arr2[a++]=arr[index1++];
            }
            else
            {
                arr2[a++]=arr[index1++];
            }
        }
        while(index1<=mid)
        {
            arr2[a++]=arr[index1++];
        }
    }
}

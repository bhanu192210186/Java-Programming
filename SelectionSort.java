import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        selection(arr);
         System.out.println(Arrays.toString(arr));
    }
    static void selection(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            int last= arr.length-i-1;
            int first=maximum(arr, last);
            swap(arr,first,last);
        }
    }
    static int maximum(int[] arr, int last)
    {
        int max= 0;
        for (int i = 0; i <=last; i++) {
            if(arr[max]<arr[i])
            {
                max=i;
            }
        }
        return max;
    }
    static void swap(int[] arr,int first,int second)
    {
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}

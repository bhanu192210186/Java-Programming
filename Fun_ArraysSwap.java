import java.util.Arrays;

public class Fun_ArraysSwap {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        System.out.println(Arrays.toString(a));
        swap(a,0,1);
//        System.out.println(Arrays.toString(a));
        //reverse(a);
        System.out.println(Arrays.toString(a));
    }
//    static void reverse(int[] arr)
//    {
//        int s=0;
//        int e=arr.length-1;
//        while(s<e)
//        {
//           swap(arr,s,e);
//           s++;
//           e--;
//        }
//    }
    static void swap(int[] a,int b,int c)
    {
        int temp=a[b];
        a[b]=a[c];
        a[c]=temp;
    }
}

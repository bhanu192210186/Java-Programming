public class SortedArray {
    public static boolean sorted(int[] arr,int i)
    {
        if(i==arr.length-1)
        {
            return true;
        }
        else if(arr[i]<arr[i+1])
        {
            return sorted(arr,i+1);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr={1,2,5,4,8,9};
        System.out.println(sorted(arr,0));
    }
}

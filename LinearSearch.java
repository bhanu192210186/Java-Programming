public class LinearSearch {
    public  static boolean ls(int[] arr,int tar,int i)
    {
        if(i==arr.length)
        {
            return false;
        }
        else if(arr[i]==tar)
        {
            return true;
        }
        return ls(arr,tar,i+1);
    }

    public static void main(String[] args) {
        int[] arr={1,3,0,18,9};
        System.out.println(ls(arr,9,0));
    }
}

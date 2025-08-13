public class MissingNumbers2 {
    public static void main(String[] args) {
        int[] arr={1,0,3,2};
        System.out.println(missing(arr));
    }
    static int missing(int[] arr)
    {
        int max=arr.length;
        int sum=0;
        sum=max*(max+1)/2;
        int OrgSum=0;
        for (int i = 0; i < arr.length; i++) {
            OrgSum+=arr[i];
        }
        return sum-OrgSum;
    }
}

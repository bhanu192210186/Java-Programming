import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
//        int[] arr=new int[n];
//        System.out.println("Enter the elements");
//        for(int i=0;i<n;i++)
//        {
//            arr[i]=sc.nextInt();
//        }
        System.out.println("Enter the target:");
        int tar=sc.nextInt();
        int start=0;
        int end=n;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(mid*mid==tar)
            {
                System.out.println(mid);
                break;
            }
            else if(mid*mid>tar)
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

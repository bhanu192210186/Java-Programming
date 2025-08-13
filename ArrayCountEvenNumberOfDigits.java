import java.util.Scanner;

public class ArrayCountEvenNumberOfDigits {
    public static void main(String[] args) {
        System.out.println("Enter the number of numbers in Array:");
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the numbers in array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }
        int ans=CountEvenNumbers(arr);
        System.out.println(ans);
    }
    static int CountEvenNumbers(int[] arr)
    {
        if(arr.length<=0)
        {
            return 0;
        }
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            int d=0;
            while(arr[i]>0)
            {
                int rem=arr[i]%10;
                d++;
                arr[i]=arr[i]/10;
            }
            if(d%2==0)
            {
              count++;
            }
        }
        return count;
    }
}

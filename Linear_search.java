import java.util.Scanner;

public class Linear_search {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n=input.nextInt();
        int[] nums= new int[n];
        System.out.println("Enter the elements");
        for(int i=0;i<n;i++)
        {
         nums[i]=input.nextInt();
        }
        System.out.println("Enter the element to search in linear search:");
        int target=input.nextInt();
        int ans=linear_search(nums,target);
        System.out.println(ans);
    }
    static int linear_search(int[] nums,int target)
    {
        if(nums.length<=0)
        {
            return -1;
        }
        for(int i=0;i<nums.length;i++)
        {
         if(nums[i]==target)
         {
             return i;
         }
        }
        return -1;
    }
}

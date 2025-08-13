import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args)
    {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] arr={"Even","Odd"};
        System.out.println(arr[n%2]);
    }
}

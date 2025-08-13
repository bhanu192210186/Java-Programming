import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=input.nextInt();
        int rem;
        int res=0;
        while(n>0)
        {
            rem=n%10;
            res=res*10+rem;
            n=n/10;
        }
        System.out.println("Reverese of number is:"+res);
    }
}

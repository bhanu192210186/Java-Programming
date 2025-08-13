import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=2;i<n;i++)
        {
            System.out.println(i+" "+isPrime(i));
        }
    }
    public static boolean isPrime(int n)
    {
        int c=2;
        while(c*c<=n) //squaring on bothsides
        {
            if(n%c==0)
            {
                return false;
            }
            c++;
        }
        return true;
    }

}
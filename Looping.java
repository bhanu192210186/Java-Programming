import java.util.Scanner;

public class Looping {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<n;i++)
        {
           if(n%i==0)
           {
               System.out.println("Factors are:"+i);
               sum++;
           }
        }
        System.out.println("Count of factor for given number is:"+sum);
    }
}